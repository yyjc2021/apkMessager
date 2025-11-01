package p000X;

import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.dataload.BiimThreadActionSystemDataLoader;
import com.facebook.msys.mca.MailboxNullable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ARv, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21571ARv implements Runnable {
    public static final String __redex_internal_original_name = "BiimThreadActionSystemDataLoader$threadActionSystemStatusCallback$1$1";
    public final /* synthetic */ BiimThreadActionSystemDataLoader A00;
    public final /* synthetic */ MailboxNullable A01;

    @NeverInline
    public RunnableC21571ARv(BiimThreadActionSystemDataLoader biimThreadActionSystemDataLoader, MailboxNullable mailboxNullable) {
        this.A01 = mailboxNullable;
        this.A00 = biimThreadActionSystemDataLoader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        EnumC681638s enumC681638s;
        ECS ecs = (ECS) this.A01.value;
        if (ecs != null) {
            BiimThreadActionSystemDataLoader biimThreadActionSystemDataLoader = this.A00;
            if (C18N.A04(ecs) > 0) {
                string = ecs.mResultSet.getString(0, 0);
                C24750yX.A0C(string);
            } else {
                string = "";
            }
            synchronized (biimThreadActionSystemDataLoader.A01) {
                if (!C24750yX.areEqual(biimThreadActionSystemDataLoader.A01, string)) {
                    biimThreadActionSystemDataLoader.A01 = string;
                    C180548eO c180548eO = biimThreadActionSystemDataLoader.A08;
                    EnumC681638s[] enumC681638sArrValues = EnumC681638s.values();
                    int length = enumC681638sArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            enumC681638s = null;
                            break;
                        }
                        enumC681638s = enumC681638sArrValues[i];
                        if (C24750yX.areEqual(enumC681638s.key, string)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    c180548eO.A01(EnumC681638s.class, enumC681638s);
                }
            }
        }
    }
}
