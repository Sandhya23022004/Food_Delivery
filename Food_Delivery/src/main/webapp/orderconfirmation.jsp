<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Order Confirmed</title>

    <style>
        body {
            margin: 0;
            font-family: "Segoe UI", sans-serif;
            background: #f2f2f2;
        }

        /* NAVBAR */
        .navbar {
            background: linear-gradient(90deg, #ff512f, #dd2476);
            padding: 15px 30px;
            color: white;
            font-size: 22px;
            font-weight: bold;
        }

        /* CONFIRMATION BOX */
        .confirmation-container {
            max-width: 500px;
            background: white;
            margin: 80px auto;
            padding: 40px;
            border-radius: 12px;
            text-align: center;
            box-shadow: 0 8px 20px rgba(0,0,0,0.15);
        }

        .success-icon {
            width: 90px;
            height: 90px;
            background: #2ecc71;
            color: white;
            font-size: 45px;
            border-radius: 50%;
            line-height: 90px;
            margin: 0 auto 20px;
        }

        h1 {
            color: #333;
            margin-bottom: 10px;
        }

        .thank-you {
            font-size: 16px;
            color: #666;
            margin-bottom: 30px;
        }

        /* ORDER DETAILS */
        .order-details {
            text-align: left;
            margin-bottom: 30px;
        }

        .order-details div {
            display: flex;
            justify-content: space-between;
            padding: 10px 0;
            font-size: 15px;
            border-bottom: 1px dashed #ddd;
        }

        .order-details div span:last-child {
            font-weight: bold;
        }

        /* BUTTON */
        .home-btn {
            background: linear-gradient(90deg, #ff512f, #dd2476);
            border: none;
            padding: 14px 30px;
            font-size: 16px;
            color: white;
            border-radius: 8px;
            cursor: pointer;
        }

        .home-btn:hover {
            opacity: 0.9;
        }
    </style>
</head>

<body>

    <!-- NAVBAR -->
    <div class="navbar">
        🍽️ FoodieHub
    </div>

    <!-- CONFIRMATION CONTENT -->
    <div class="confirmation-container">

        <div class="success-icon">✔</div>

        <h1>Order Confirmed!</h1>
        <p class="thank-you">
            Thank you for ordering with FoodieHub.  
            Your payment was successful and your food is being prepared 🍕🍔
        </p>

        <div class="order-details">
            <div>
                <span>Order ID</span>
                <span>FD123456</span>
            </div>

            <div>
                <span>Estimated Delivery</span>
                <span>30 - 40 mins</span>
            </div>

            <div>
                <span>Payment Mode</span>
                <span>Online Payment</span>
            </div>

            
        </div>

        <a href="restaurant"><button class="home-btn" onclick="restaurant">
            Continue Ordering
        </button>
        </a>
    </div>

</body>
</html>
