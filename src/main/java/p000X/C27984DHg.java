package p000X;

import android.content.Context;
import com.encryptedbackups.statemanager.model.AddDeviceException;
import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DHg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27984DHg implements C48Y {

    /* renamed from: $t */
    public final int f1218$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C27984DHg(int i, Object obj, Object obj2, Object obj3) {
        this.f1218$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01c4  */
    @Override // p000X.C48Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        D9G d9g;
        String str;
        C22G c22gA0G;
        C23J c23j;
        CLF clf;
        String strA00;
        Function1 function1;
        CKQ ckq;
        switch (this.f1218$t) {
            case 0:
                AbstractC11950Wl abstractC11950Wl = (AbstractC11950Wl) obj;
                if (abstractC11950Wl != null) {
                    if (abstractC11950Wl instanceof C0V9) {
                        String str2 = new String(((C0V9) abstractC11950Wl).A00, AnonymousClass062.A05);
                        C22447Aln c22447Aln = (C22447Aln) this.A02;
                        c22447Aln.A00 = true;
                        if (str2.length() == 0) {
                            ((L8B) C273418w.A0D(c22447Aln.A03)).A0A("machine_id_restore_empty");
                        } else {
                            ((C22I) this.A01).A05(str2);
                            c22447Aln.A01 = false;
                        }
                    } else {
                        if (!(abstractC11950Wl instanceof C11700Vi)) {
                            throw C18N.A16();
                        }
                        ((C22447Aln) this.A02).A00 = true;
                    }
                }
                ((C22I) this.A01).A03();
                ((C22447Aln) this.A02).A01 = false;
                return;
            case 1:
                Object objA00 = (CP8) obj;
                D8b d8b = (D8b) this.A02;
                D8b.A02(d8b, "RESTORE_BACKUP_BLOCK_STORE_API_END");
                if (!(objA00 instanceof C93844aN)) {
                    if ((objA00 instanceof C23227AzL) && (((C23227AzL) objA00).A00 instanceof WrongRecoveryCodeException)) {
                        THD thd = d8b.A01;
                        if (thd != null) {
                            thd.A01();
                            D8b.A01(d8b, "RESTORE_BACKUP_BLOCK_STORE_WRONG_CODE");
                            d9g = (D9G) C273418w.A0D(d8b.A06);
                            str = "WRONG_CODE";
                        }
                        C24750yX.A0O("localStorageManager");
                        throw C0RU.createAndThrow();
                    }
                    D8b.A01(d8b, "RESTORE_BACKUP_BLOCK_STORE_ADD_DEVICE_ERROR");
                    d9g = (D9G) C273418w.A0D(d8b.A06);
                    str = "FAILED_ADD_DEVICE";
                    d9g.A05(str);
                    c22gA0G = AbstractC22357AkI.A0G(d8b.A08);
                    c23j = d8b.A03;
                    clf = CLF.A02;
                    c22gA0G.A01(c23j, clf);
                    C22I c22i = (C22I) this.A00;
                    if (objA00 == null) {
                    }
                    c22i.A05(objA00);
                    return;
                }
                D8b.A02(d8b, "RESTORE_BACKUP_BLOCK_STORE_ADD_DEVICE_SUCCESS");
                ((D9G) C273418w.A0D(d8b.A06)).A05("SUCCESS");
                D9G d9g2 = (D9G) C273418w.A0D(d8b.A06);
                Long l = d9g2.A00;
                if (l != null) {
                    D9G.A01(d9g2, l, "RESTORED");
                }
                AbstractC22356AkH.A0T(d8b.A09).A05(C0RG.A00);
                AbstractC22356AkH.A0T(d8b.A09).A06(C0RG.A0C);
                DMQ dmq = (DMQ) C273418w.A0D(d8b.A05);
                Long l2 = dmq.A00;
                if (l2 != null) {
                    AbstractC22360AkL.A1A(dmq.A01, l2.longValue());
                    dmq.A00 = null;
                }
                C23229AzN c23229AzN = (C23229AzN) this.A01;
                if (c23229AzN.A01 != null) {
                    THD thd2 = d8b.A01;
                    if (thd2 != null) {
                        thd2.A05(c23229AzN.A00);
                    }
                    C24750yX.A0O("localStorageManager");
                    throw C0RU.createAndThrow();
                }
                c22gA0G = AbstractC22357AkI.A0G(d8b.A08);
                c23j = d8b.A03;
                clf = CLF.A06;
                c22gA0G.A01(c23j, clf);
                C22I c22i2 = (C22I) this.A00;
                if (objA00 == null) {
                    objA00 = C23227AzL.A00(new AddDeviceException());
                }
                c22i2.A05(objA00);
                return;
            case 2:
                boolean z = obj instanceof C93844aN;
                C27382Cty c27382Cty = (C27382Cty) this.A02;
                StringBuilder sbA0n = AnonymousClass001.A0n("Reset to ");
                Object obj2 = this.A01;
                if (z) {
                    sbA0n.append(obj2);
                    strA00 = " Success";
                } else {
                    sbA0n.append(obj2);
                    strA00 = AnonymousClass000.A00(154);
                }
                C27382Cty.A00((Context) this.A00, AnonymousClass001.A0e(strA00, sbA0n), 0);
                ((C21y) C273418w.A0D(c27382Cty.A0G)).A05("DevOptions.resetOnboardingDecision");
                return;
            case 3:
                CP8 cp8 = (CP8) obj;
                String str3 = cp8 instanceof C93844aN ? ((C26214CYv) ((C93844aN) cp8).A00).A01 : null;
                C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(((C27382Cty) this.A02).A0A)).A04((Context) this.A01);
                c23061AwOA04.A0P("Generate one-time code");
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Client type ");
                sbA0k.append(this.A00);
                sbA0k.append("\n\nYour code is ");
                sbA0k.append(str3);
                c23061AwOA04.A0J(AnonymousClass001.A0g(sbA0k, '?'));
                c23061AwOA04.A0G(DialogInterfaceOnClickListenerC27898DCm.A00, "OK");
                c23061AwOA04.A03();
                return;
            default:
                CP8 cp82 = (CP8) obj;
                if (cp82 instanceof C93844aN) {
                    C27625Cyq c27625Cyq = (C27625Cyq) ((C93844aN) cp82).A00;
                    C18960nH.A0E("EncryptedBackupsMetaOwnedHelpers", AnonymousClass001.A0Z(c27625Cyq, "Is meta-owned backup: ", AnonymousClass001.A0k()));
                    if (c27625Cyq.A01) {
                        String str4 = c27625Cyq.A00;
                        if (str4 != null) {
                            String strA002 = C105164we.A00();
                            C34446GSu c34446GSu = (C34446GSu) this.A02;
                            if (C34446GSu.A07(c34446GSu)) {
                                C34446GSu.A00(c34446GSu).markerPoint(948058566, 0, "SPECTRA_EB_ADD_DEVICE_START");
                            }
                            C27992DHo.A00(((C22A) this.A01).A0E(CLS.A0D, str4, strA002, AbstractC93724aA.A00(977), null), this.A00, c34446GSu, 20);
                            return;
                        }
                        C18960nH.A0E("EncryptedBackupsMetaOwnedHelpers", "Meta-owned backup but no recovery code available");
                        C34446GSu c34446GSu2 = (C34446GSu) this.A02;
                        if (C34446GSu.A07(c34446GSu2)) {
                            AbstractC22362AkN.A1Q(c34446GSu2, C34446GSu.A00(c34446GSu2), "IS_META_OWNED_EB_NO_RECOVERY_CODE");
                        }
                        function1 = (Function1) this.A00;
                        ckq = CKQ.A07;
                    } else {
                        C34446GSu.A02((C34446GSu) this.A02);
                        function1 = (Function1) this.A00;
                        ckq = CKQ.A05;
                    }
                } else {
                    if (cp82 instanceof C23227AzL) {
                        C18960nH.A0H("EncryptedBackupsMetaOwnedHelpers", "Failed to check if backup is meta-owned", ((C23227AzL) cp82).A00);
                    } else {
                        if (cp82 != null) {
                            throw C18N.A16();
                        }
                        C18960nH.A0E("EncryptedBackupsMetaOwnedHelpers", "Meta-owned backup result is null");
                    }
                    C34446GSu.A02((C34446GSu) this.A02);
                    function1 = (Function1) this.A00;
                    ckq = CKQ.A03;
                }
                function1.invoke(ckq);
                return;
        }
    }
}
