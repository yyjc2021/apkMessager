package p000X;

import android.app.Dialog;
import android.os.Message;
import java.lang.reflect.Field;

/* renamed from: X.5zk */
/* loaded from: classes4.dex */
public abstract class AbstractC127575zk {
    public static boolean A00;
    public static C7BD A01;

    public static void A00(Dialog dialog) {
        Message message;
        if (A00) {
            C7BD c7bd = A01;
            if (c7bd == null) {
                c7bd = new C7BD();
                A01 = c7bd;
            }
            if (c7bd.A03) {
                try {
                    Field field = c7bd.A00;
                    if (field == null || (message = (Message) field.get(dialog)) == null) {
                        return;
                    }
                    message.recycle();
                    field.set(dialog, null);
                } catch (Throwable th) {
                    C18960nH.A0H("DialogMemoryLeakFix", "Failed to fix dialog memory leak", th);
                }
            }
        }
    }

    public static void A01(Dialog dialog) {
        Message message;
        if (A00) {
            C7BD c7bd = A01;
            if (c7bd == null) {
                c7bd = new C7BD();
                A01 = c7bd;
            }
            if (c7bd.A03) {
                try {
                    Field field = c7bd.A01;
                    if (field == null || (message = (Message) field.get(dialog)) == null) {
                        return;
                    }
                    message.recycle();
                    field.set(dialog, null);
                } catch (Throwable th) {
                    C18960nH.A0H("DialogMemoryLeakFix", "Failed to fix dialog memory leak", th);
                }
            }
        }
    }

    public static void A02(Dialog dialog) {
        Message message;
        if (A00) {
            C7BD c7bd = A01;
            if (c7bd == null) {
                c7bd = new C7BD();
                A01 = c7bd;
            }
            if (c7bd.A03) {
                try {
                    Field field = c7bd.A02;
                    if (field == null || (message = (Message) field.get(dialog)) == null) {
                        return;
                    }
                    message.recycle();
                    field.set(dialog, null);
                } catch (Throwable th) {
                    C18960nH.A0H("DialogMemoryLeakFix", "Failed to fix dialog memory leak", th);
                }
            }
        }
    }
}
