package p000X;

import android.app.Dialog;
import android.os.Handler;
import java.util.Iterator;
import java.util.Stack;
import redex.C$StoreFenceHelper;

/* renamed from: X.Js9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41942Js9 {
    public static Stack A00;

    public static Dialog A00(String str) {
        J4U j4u;
        A01();
        Stack stack = A00;
        if (stack == null || (j4u = (J4U) stack.peek()) == null) {
            return null;
        }
        String str2 = j4u.A01;
        Handler handler = C42033JuD.A00;
        if (AbstractC57752iI.A00(str, str2)) {
            return (Dialog) j4u.A02.get();
        }
        return null;
    }

    public static void A01() {
        Stack stack;
        Stack stack2 = A00;
        if (stack2 != null) {
            int size = stack2.size();
            while (true) {
                size--;
                stack = A00;
                if (size < 0) {
                    break;
                } else if (((J4U) stack.get(size)).A02.get() == null) {
                    A00.removeElementAt(size);
                }
            }
            if (stack.empty()) {
                A00 = null;
            }
        }
    }

    public static void A02(Dialog dialog) {
        Stack stack = A00;
        if (stack != null) {
            Iterator it = stack.iterator();
            while (it.hasNext()) {
                Object obj = ((J4U) it.next()).A02.get();
                if (obj == null || obj == dialog) {
                    it.remove();
                }
            }
        }
    }

    public static void A03(Dialog dialog, String str, int i) {
        A01();
        Stack stack = A00;
        if (stack == null) {
            stack = new Stack();
            A00 = stack;
        }
        J4U j4u = new J4U();
        j4u.A00 = i;
        j4u.A02 = AbstractC93734aB.A1C(dialog);
        j4u.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        stack.push(j4u);
    }
}
