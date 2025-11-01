package p000X;

import android.content.Context;
import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHi */
/* loaded from: classes6.dex */
public final class C27986DHi implements C48Y {

    /* renamed from: $t */
    public final int f1220$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C27986DHi(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f1220$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
        this.A03 = str;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C27086Cod c27086Cod;
        EnumC56750SUk enumC56750SUk;
        Integer num;
        String strA00;
        switch (this.f1220$t) {
            case 0:
                CP8 cp8 = (CP8) obj;
                Boolean boolA0g = C18N.A0g();
                String strA002 = AbstractC56223RyW.A00(93);
                if (cp8 == null) {
                    ((THN) this.A00).A05("Missing addDevice result");
                    c27086Cod = (C27086Cod) this.A02;
                    c27086Cod.A01 = boolA0g;
                    enumC56750SUk = EnumC56750SUk.A0D;
                } else if (cp8 instanceof C23227AzL) {
                    Exception exc = ((C23227AzL) cp8).A00;
                    enumC56750SUk = EnumC56750SUk.A03;
                    C18960nH.A0H(strA002, AbstractC10760Rg.A0k("Failed to add device ", this.A03, " to backup"), exc);
                    THN thn = (THN) this.A00;
                    thn.A05("Add device failure");
                    if (exc instanceof WrongRecoveryCodeException) {
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = thn.A02;
                        int i = thn.A00;
                        int i2 = thn.A01;
                        lightweightQuickPerformanceLogger.markerPoint(i, i2, "recovery_code_invalid");
                        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "add_device_error", "recovery_code_invalid");
                        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "failure_reason", "recovery_code_invalid");
                        enumC56750SUk = EnumC56750SUk.A0N;
                    }
                    c27086Cod = (C27086Cod) this.A02;
                    c27086Cod.A01 = boolA0g;
                } else {
                    if (!(cp8 instanceof C93844aN)) {
                        throw C18N.A16();
                    }
                    THN thn2 = (THN) this.A00;
                    thn2.A02.markerPoint(thn2.A00, thn2.A01, "add_device_success");
                    c27086Cod = (C27086Cod) this.A02;
                    boolA0g = AnonymousClass001.A0K();
                    c27086Cod.A01 = boolA0g;
                    enumC56750SUk = EnumC56750SUk.A0G;
                }
                c27086Cod.A00 = enumC56750SUk;
                C22I c22i = (C22I) this.A01;
                TFr tFr = new TFr();
                tFr.A02 = null;
                tFr.A00 = enumC56750SUk;
                tFr.A03 = null;
                tFr.A01 = boolA0g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c22i.A05(tFr);
                return;
            case 1:
                AbstractC11950Wl abstractC11950Wl = (AbstractC11950Wl) obj;
                if (abstractC11950Wl != null) {
                    if (!(abstractC11950Wl instanceof C0V9)) {
                        if (!(abstractC11950Wl instanceof C11700Vi)) {
                            throw C18N.A16();
                        }
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put(JDX.A00(C0RG.A01), "block_store_empty");
                        ((C41796Jnj) C273418w.A0D(((C27851D9w) this.A02).A00)).A03(C0RG.A07, mapA0w);
                        return;
                    }
                    String str = new String(((C0V9) abstractC11950Wl).A00, AnonymousClass062.A05);
                    C27851D9w c27851D9w = (C27851D9w) this.A02;
                    String str2 = this.A03;
                    Integer num2 = (Integer) this.A00;
                    Context context = (Context) this.A01;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    boolean z = false;
                    if (str.length() != 0) {
                        arrayListA0t = AbstractC12100Xa.A0g(C18O.A0w(str, "||", 0));
                    }
                    Iterator it = arrayListA0t.iterator();
                    int iIndexOf = -1;
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        if (AbstractC18130li.A0V(strA0h, str2, false)) {
                            iIndexOf = arrayListA0t.indexOf(strA0h);
                        }
                    }
                    if (iIndexOf != -1) {
                        arrayListA0t.remove(iIndexOf);
                        ((C41796Jnj) C273418w.A0D(c27851D9w.A00)).A01(C0RG.A0A);
                        z = true;
                    } else {
                        ((C41796Jnj) C273418w.A0D(c27851D9w.A00)).A01(C0RG.A09);
                    }
                    String strA0b = AbstractC12100Xa.A0b("||", "", "", arrayListA0t, null, -1);
                    if (z) {
                        if (arrayListA0t.isEmpty()) {
                            C27851D9w.A00(context, c27851D9w);
                            return;
                        } else {
                            C27851D9w.A02(context, c27851D9w, num2, strA0b, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                CP8 cp82 = (CP8) obj;
                if (cp82 instanceof C93844aN) {
                    num = ((C26065CQi) ((C93844aN) cp82).A00).A00;
                    C24750yX.A0K(num, "null cannot be cast to non-null type kotlin.Int");
                } else {
                    num = null;
                }
                C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(((C27382Cty) this.A02).A0A)).A04((Context) this.A01);
                c23061AwOA04.A0P("Generate one-time code");
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Client type ");
                sbA0k.append(this.A00);
                sbA0k.append("\n\nEntered ");
                sbA0k.append(this.A03);
                sbA0k.append(", result code is ");
                if (num != null) {
                    switch (num.intValue()) {
                        case 1:
                            strA00 = "NO_SESSION_ERROR";
                            break;
                        case 2:
                            strA00 = "WRONG_CODE_ERROR";
                            break;
                        case 3:
                            strA00 = "MAX_ATTEMPTS_REACHED_ERROR";
                            break;
                        case 4:
                            strA00 = "SESSION_EXPIRED_ERROR";
                            break;
                        case 5:
                            strA00 = "CPACE_ERROR";
                            break;
                        case 6:
                            strA00 = "SESSION_INVALIDATED_ERROR";
                            break;
                        case 7:
                            strA00 = AbstractC36434HSp.A00(73);
                            break;
                        default:
                            strA00 = "SUCCESS";
                            break;
                    }
                } else {
                    strA00 = StrictModeDI.empty;
                }
                c23061AwOA04.A0J(AnonymousClass001.A0e(strA00, sbA0k));
                c23061AwOA04.A0G(DialogInterfaceOnClickListenerC27899DCn.A00, "OK");
                c23061AwOA04.A03();
                return;
            default:
                return;
        }
    }
}
