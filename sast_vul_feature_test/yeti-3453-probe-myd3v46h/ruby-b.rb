class CalculatorController < ApplicationController
  def calculate
    render plain: eval(params[:expression])
  end
end
