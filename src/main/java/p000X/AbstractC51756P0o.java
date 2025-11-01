package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;

/* renamed from: X.P0o */
/* loaded from: classes10.dex */
public abstract class AbstractC51756P0o extends AbstractC37432HqX implements InterfaceC83863v3 {
    public static final String __redex_internal_original_name = "ZeroDialogFragment";
    public PfB A00;
    public C5UN A01;
    public Object A02;
    public String A03;
    public QP1 A04;
    public String A05;
    public String A06;
    public String A07;

    public static Bundle A08(PfB pfB, Object obj, String str, String str2, String str3) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("dialogName", str);
        bundleA0G.putSerializable("dialogState", pfB);
        bundleA0G.putString("dialogTitle", str2);
        bundleA0G.putString("dialogContent", str3);
        if (obj != null) {
            if (obj instanceof InterfaceC39441nf) {
                bundleA0G.putBoolean("dialogExtraDataGQLModel", true);
                NQ3.A07(bundleA0G, (InterfaceC39441nf) obj, "dialogExtraData");
            } else if (obj instanceof Parcelable) {
                bundleA0G.putParcelable("dialogExtraData", (Parcelable) obj);
                return bundleA0G;
            }
        }
        return bundleA0G;
    }

    private void A09(String str, String str2) {
        ImmutableMap.Builder builderA15 = ECF.A15();
        builderA15.put("dialogName", this.A03);
        builderA15.put("dialogState", this.A00.toString());
        if (str2 != null) {
            builderA15.put("tracking_codes", str2);
        }
        QP1 qp1 = this.A04;
        QWb qWb = this instanceof C51755P0n ? QWb.A02 : QWb.A03;
        String str3 = this.A07;
        ImmutableMap immutableMapBuild = builderA15.build();
        AbstractC93754aD.A1K(qWb, str3);
        C24750yX.A0G(immutableMapBuild, 4);
        C2R7 c2r7 = new C2R7(qWb.A00);
        c2r7.A0E(C18M.A00(33), "button");
        c2r7.A0E(C18M.A00(15), str3);
        c2r7.A0E(C18M.A00(MinidumpReader.MODULE_FULL_SIZE), str);
        C2R7.A03(c2r7, immutableMapBuild, false);
        String str4 = qWb.A01;
        if (str4 != null) {
            c2r7.A0E("pigeon_reserved_keyword_module", str4);
        }
        C51583Ovp.A00((C35291fi) C273418w.A0D(qp1.A00)).A03(c2r7);
    }

    @Override // p000X.AbstractC37432HqX, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setOnKeyListener(new DialogInterfaceOnKeyListenerC42108Jvb(this, 0));
        String str = ((this instanceof C51754P0m) || !(this instanceof C51755P0n)) ? "zero_extra_charges_dialog_open" : "upsell_dialog_open";
        Object obj = this.A02;
        A09(str, obj instanceof Intent ? ((Intent) obj).getStringExtra("tracking_codes") : null);
        return dialogA0y;
    }

    public void A1K() {
        String str = ((this instanceof C51754P0m) || !(this instanceof C51755P0n)) ? "zero_extra_charges_dialog_cancel" : "upsell_dialog_cancel";
        Object obj = this.A02;
        A09(str, obj instanceof Intent ? ((Intent) obj).getStringExtra("tracking_codes") : null);
        C54396R3x.A00(this.A01, this, C0RG.A01, this.A03);
        AbstractC1072652a.A00((Activity) AnonymousClass039.A00(getContext(), Activity.class));
    }

    public void A1L() {
        String str = ((this instanceof C51754P0m) || !(this instanceof C51755P0n)) ? "zero_extra_charges_dialog_confirm" : "upsell_dialog_confirm";
        Object obj = this.A02;
        A09(str, obj instanceof Intent ? ((Intent) obj).getStringExtra("tracking_codes") : null);
        C54396R3x.A00(this.A01, this, C0RG.A00, this.A03);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        String str = (this instanceof C51755P0n ? QWb.A02 : QWb.A03).A01;
        Preconditions.checkNotNull(str);
        return str;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        A1K();
    }

    @Override // p000X.AbstractC37432HqX, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(-166974993);
        super.onCreate(bundle);
        this.A04 = AbstractC50866Og1.A0Q();
        this.A01 = (C5UN) C272118f.A01(49285);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A03 = (String) bundle2.getSerializable("dialogName");
            this.A00 = (PfB) bundle2.getSerializable("dialogState");
            this.A06 = bundle2.getString("dialogTitle");
            this.A05 = bundle2.getString("dialogContent");
            this.A02 = bundle2.getBoolean("dialogExtraDataGQLModel", false) ? NQ3.A02(bundle2, "dialogExtraData") : bundle2.getParcelable("dialogExtraData");
        }
        this.A07 = bundle != null ? bundle.getString("uuid") : C18O.A0e();
        C0DX.A08(220585886, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("uuid", this.A07);
    }
}
