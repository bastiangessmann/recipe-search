$(document).ready(function () {

    //Lazy loading
    var bLazy = new Blazy({
        success: function(element){
            setTimeout(function(){
                var parent = element.parentNode;
                parent.className = parent.className.replace(/\bloading\b/,'');
            }, 200);
        }
    });

    if('ontouchstart' in document.documentElement) {
        document.querySelector('.js-ex').setAttribute('style', 'overflow-x: scroll;');
        document.querySelector('.html-ex').setAttribute('style', 'overflow-x: scroll;');
    }


    //Add ingredient
    $(document).on('click', '.ingredient_btn_add', function () {
        var ingredientRows = $('.ingredient-row');
        var newRowIndex = ingredientRows.length;

        //Insert new row
        var newRow = ingredientRows.first().clone();
        newRow.insertAfter(ingredientRows.last());

        //Reset text
        newRow.find('input.ingredient-amount').val('');
        newRow.find('input.ingredient-ingredient').val('');

        //Set attributes for new row
        setIngredientProps(newRow, newRowIndex)
    });

    //Delete ingredient
    $(document).on('click', '.ingredient_btn_rm', function () {
        if ($('.ingredient-row').length > 1) {
            $(this).closest('.ingredient-row').remove();
            //Set attributes for all rows
            $('.ingredient-row').each(function (index) {
                //Row
                $(this).prop('id', 'row' + index);
                //Ingredient
                setIngredientProps($(this), index);
            });
        } else {
            $(this).addClass('forbidden');
            alert($(this).data('error-message'));
        }
    });

    //Disable cursor
    $(document).on('mouseover', '.ingredient_btn_rm', function () {
        if ($('.ingredient-row').length <= 1) {
            $(this).addClass('forbidden');
        } else {
            $('.forbidden').each(function () {
                $(this).removeClass('forbidden');
            });
        }
    });

    function setIngredientProps(ingredientRow, id) {
        //Ingredient amount
        var amount = ingredientRow.find('input.ingredient-amount');
        amount.prop('id', 'ingredients' + id + '.amount');
        amount.prop('name', 'ingredients[' + id + '].amount');

        //Ingredient ingredient
        var ingredient = ingredientRow.find('input.ingredient-ingredient');
        ingredient.prop('id', 'ingredients' + id + '.ingredient');
        ingredient.prop('name', 'ingredients[' + id + '].ingredient');
    }

    //Change language
    $('.langpicker').click(function () {
        window.location = $(this).data('lang');
    });

    //Delete recipe
    jQuery('#recipe_btn_remove').on('click', function () {
        var trans_text = jQuery('#recipe_btn_remove').data('text');

        if (confirm(trans_text)) {
            jQuery.ajax({
                method: 'POST',
                url: $(this).data('url')
            })
                .done(function () {
                    window.location = getContextPath() + "/recipelist";
                });
        }
    });


    $(window).on("unload", function () {
        //clean up click listeners on leaving page
        $('.ingredient_btn_add').off("click");
        $('#ingredient_container').off("click");
        $('.langpicker').off("click");
        $('#recipe_btn_edit').off("click");
        $('#recipe_btn_remove').off("click");
        $('')
    });

    function getContextPath() {
        return $("meta[name=ctx]").attr('content');
    }
});