package androidx.work;

import androidx.lifecycle.MutableLiveData;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC102974rb;
import p000X.C103024rg;
import p000X.C24750yX;
import p000X.C4rX;
import p000X.InterfaceC161317gv;
import p000X.InterfaceC161667hU;

/* loaded from: classes4.dex */
public abstract class OperationKt {
    public static final C103024rg A00(final InterfaceC161317gv interfaceC161317gv, final String str, final Executor executor, final Function0 function0) {
        C24750yX.A0G(interfaceC161317gv, 0);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(executor, 2);
        final MutableLiveData mutableLiveData = new MutableLiveData(C4rX.A00);
        return new C103024rg(mutableLiveData, AbstractC102974rb.A00(new InterfaceC161667hU() { // from class: X.4ra
            @Override // p000X.InterfaceC161667hU
            public final Object AAT(final C102984rc c102984rc) {
                Executor executor2 = executor;
                final InterfaceC161317gv interfaceC161317gv2 = interfaceC161317gv;
                final String str2 = str;
                final Function0 function02 = function0;
                final MutableLiveData mutableLiveData2 = mutableLiveData;
                C24750yX.A0G(c102984rc, 5);
                executor2.execute(new Runnable() { // from class: X.4rf
                    public static final String __redex_internal_original_name = "OperationKt$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        String str3 = str2;
                        Function0 function03 = function02;
                        MutableLiveData mutableLiveData3 = mutableLiveData2;
                        C102984rc c102984rc2 = c102984rc;
                        boolean zA04 = AbstractC12320Yq.A04();
                        if (zA04) {
                            try {
                                AbstractC12320Yq.A01(str3);
                            } finally {
                                if (zA04) {
                                    AbstractC12330Yr.A00();
                                }
                            }
                        }
                        try {
                            function03.invoke();
                            C4rY c4rY = C4rX.A01;
                            mutableLiveData3.postValue(c4rY);
                            c102984rc2.A00(c4rY);
                        } catch (Throwable th) {
                            mutableLiveData3.postValue(new C7N0(th) { // from class: X.2yw
                                public final Throwable A00;

                                {
                                    this.A00 = th;
                                }

                                public String toString() {
                                    return AbstractC10760Rg.A0k("FAILURE (", this.A00.getMessage(), ")");
                                }
                            });
                            c102984rc2.A01(th);
                        }
                    }
                });
                return C0Es.A00;
            }
        }));
    }
}
