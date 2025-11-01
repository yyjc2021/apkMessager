package p000X;

import android.util.SparseArray;
import com.facebook.common.mindeputils.IVerboseDebuggable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0fh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC15660fh implements IVerboseDebuggable {
    A0F(-1, "UNDEFINED", null),
    A0E(0, "PRE_ON_CREATE", null),
    A07(1, "ON_CREATE", null),
    A0C(2, "ON_START", null),
    A0B(3, "ON_RESUME", "android.app.servertransaction.ResumeActivityItem"),
    A09(4, "ON_PAUSE", "android.app.servertransaction.PauseActivityItem"),
    A0D(5, "ON_STOP", "android.app.servertransaction.StopActivityItem"),
    A08(6, "ON_DESTROY", "android.app.servertransaction.DestroyActivityItem"),
    A0A(7, "ON_RESTART", null);

    public static int A00 = -1;
    public static SparseArray A01;
    public static Class A02;
    public static boolean A03;
    public static EnumC15660fh[] A04;
    public static final C09990Nr A05 = C09990Nr.A00("AospActivityLifecycleItemInfo");
    public final String activityLifecycleClassName;
    public final String expectedFieldName;
    public final int expectedNum;
    public int mLifecycleNum;
    public boolean mTriedToFindLifecycleNum = false;

    @Override // java.lang.Enum
    public String toString() {
        return AbstractC10760Rg.A12("Lifecycle ", name(), "(", this.mTriedToFindLifecycleNum ? Integer.toString(this.mLifecycleNum) : "not yet inited", ")");
    }

    EnumC15660fh(int i, String str, String str2) {
        this.expectedNum = i;
        this.expectedFieldName = str;
        this.activityLifecycleClassName = str2;
        this.mLifecycleNum = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(EnumC15660fh enumC15660fh, C17140ji c17140ji) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        int iIntValue;
        Object objA0N;
        AnonymousClass066.A00(c17140ji);
        if (enumC15660fh.mTriedToFindLifecycleNum) {
            return enumC15660fh.mLifecycleNum;
        }
        String str = enumC15660fh.expectedFieldName;
        if (str == null) {
            String str2 = enumC15660fh.activityLifecycleClassName;
            if (str2 != null) {
                try {
                    objA0N = c17140ji.A0N(str2, new Object[0], "android.app.servertransaction.ActivityLifecycleItem");
                } catch (Exception e) {
                    e.getMessage();
                }
                if (objA0N == null) {
                    iIntValue = enumC15660fh.expectedNum;
                } else {
                    Method methodA09 = C17140ji.A09(EnumC17120jf.A00, objA0N.getClass(), Integer.TYPE, "getTargetState", new Class[0]);
                    if (methodA09 != null) {
                        methodA09.setAccessible(true);
                    }
                    Integer num = (Integer) methodA09.invoke(objA0N, null);
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                }
            }
        } else {
            if (!A03) {
                Class clsA0L = c17140ji.A0L("android.app.servertransaction.ActivityLifecycleItem");
                A02 = clsA0L;
                if (clsA0L == null) {
                    C09990Nr.A02(A05, "Could not find base activity lifecycle android.app.servertransaction.ActivityLifecycleItem");
                }
                A03 = true;
            }
            Class cls = A02;
            if (cls != null) {
                try {
                    Field fieldA07 = C17140ji.A07(EnumC17120jf.A00, cls, null, str);
                    if (fieldA07 != null) {
                        fieldA07.setAccessible(true);
                    }
                    iIntValue = fieldA07.getInt(null);
                    if (Integer.valueOf(iIntValue) != null) {
                    }
                } catch (Exception e2) {
                    e2.getMessage();
                }
            }
        }
        enumC15660fh.mLifecycleNum = iIntValue;
        enumC15660fh.mTriedToFindLifecycleNum = true;
        return iIntValue;
    }
}
