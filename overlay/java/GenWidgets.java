package pk.millpro.mobile;

/** The extra home-screen widgets. Each one is a small class; the figures come from the app as JSON. */
public final class GenWidgets {
    private GenWidgets() {}
    public static class Purchase extends GenWidget { String key() { return "purch"; } boolean isList() { return false; } }
    public static class SaleReturn extends GenWidget { String key() { return "sret"; } boolean isList() { return false; } }
    public static class CashReceived extends GenWidget { String key() { return "cashrec"; } boolean isList() { return false; } }
    public static class WheatStock extends GenWidget { String key() { return "wstock"; } boolean isList() { return false; } }
    public static class Grinding extends GenWidget { String key() { return "grind"; } boolean isList() { return false; } }
    public static class ToReceive extends GenWidget { String key() { return "recv2"; } boolean isList() { return false; } }
    public static class ToPay extends GenWidget { String key() { return "pay2"; } boolean isList() { return false; } }
    public static class MonthSale extends GenWidget { String key() { return "msale"; } boolean isList() { return false; } }
    public static class Attendance extends GenWidget { String key() { return "attend"; } boolean isList() { return false; } }
    public static class TopCustomers extends GenWidget { String key() { return "topc"; } boolean isList() { return true; } }
    public static class Overdue extends GenWidget { String key() { return "overdue"; } boolean isList() { return true; } }
    public static class Orders extends GenWidget { String key() { return "orders"; } boolean isList() { return true; } }
    public static class Vehicles extends GenWidget { String key() { return "veh"; } boolean isList() { return true; } }
    public static class DayBook extends GenWidget { String key() { return "dbook"; } boolean isList() { return true; } }
    public static class Production extends GenWidget { String key() { return "prod"; } boolean isList() { return true; } }

    static final Class<?>[] ALL = { Purchase.class, SaleReturn.class, CashReceived.class, WheatStock.class, Grinding.class, ToReceive.class, ToPay.class, MonthSale.class, Attendance.class, TopCustomers.class, Overdue.class, Orders.class, Vehicles.class, DayBook.class, Production.class };
}
