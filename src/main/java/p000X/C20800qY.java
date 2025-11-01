package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: X.0qY */
/* loaded from: classes.dex */
public final class C20800qY {
    public static AbstractC20710qO A00;
    public static Executor A01;
    public static List A02;
    public static final AbstractC20710qO A03;

    static {
        C20790qX c20790qX = new C20790qX();
        A03 = c20790qX;
        A00 = c20790qX;
        A01 = Executors.newSingleThreadExecutor();
        A02 = AnonymousClass001.A0t();
    }

    public static synchronized void A00(AbstractC20710qO abstractC20710qO) {
        if (A00 != abstractC20710qO) {
            A00 = abstractC20710qO;
            List list = A02;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                A01.execute(new Runnable() { // from class: X.01Q
                    public static final String __redex_internal_original_name = "GlobalPropertiesCreator$$ExternalSyntheticLambda0";
                    public final /* synthetic */ AbstractC20710qO A00;
                    public final /* synthetic */ InterfaceC20730qR A01;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC20730qR interfaceC20730qR = interfaceC20730qR;
                        AbstractC20710qO abstractC20710qO2 = abstractC20710qO;
                        AbstractC20710qO abstractC20710qO3 = C20800qY.A00;
                        interfaceC20730qR.CTt(abstractC20710qO2);
                    }

                    public /* synthetic */ C01Q(AbstractC20710qO abstractC20710qO2, InterfaceC20730qR interfaceC20730qR) {
                        interfaceC20730qR = interfaceC20730qR;
                        abstractC20710qO = abstractC20710qO2;
                    }
                });
            }
            list.clear();
        }
    }

    public static synchronized void A01(final InterfaceC20730qR interfaceC20730qR) {
        final AbstractC20710qO abstractC20710qO = A00;
        if (abstractC20710qO != A03) {
            A01.execute(new Runnable() { // from class: X.0qP
                public static final String __redex_internal_original_name = "GlobalPropertiesCreator$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC20730qR interfaceC20730qR2 = interfaceC20730qR;
                    AbstractC20710qO abstractC20710qO2 = abstractC20710qO;
                    AbstractC20710qO abstractC20710qO3 = C20800qY.A00;
                    interfaceC20730qR2.CTt(abstractC20710qO2);
                }
            });
        } else {
            List list = A02;
            if (list.size() == 150) {
                C18960nH.A0F("Lacrima", "Too many callbacks before setInstance is called, skipping");
            }
            if (list.size() <= 150) {
                list.add(interfaceC20730qR);
            }
        }
    }
}
