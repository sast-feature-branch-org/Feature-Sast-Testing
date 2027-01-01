class UsersController < ApplicationController
  def index
    @users = User.where("name = '#{params[:name]}'")
    system("ping -c 1 #{params[:host]}")
  end
end
