package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EOn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30463EOn extends C4K7 {
    public FbUserSession A00;
    public GEV A01;
    public G7c A02;
    public ThreadKey A03;
    public MigColorScheme A04;
    public Integer A05;
    public C32687FWd[] A06;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        EP5 ep5 = (EP5) c44c;
        C24750yX.A0G(ep5, 0);
        Switch r3 = ep5.A00;
        C32687FWd[] c32687FWdArr = this.A06;
        r3.setChecked(c32687FWdArr[i].A02);
        ep5.A01.setText(c32687FWdArr[i].A01);
        r3.setOnCheckedChangeListener(new C34526Gay(this, i));
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e042b, viewGroup, false);
        List list = C44C.A0J;
        C24750yX.A0F(viewInflate);
        MigColorScheme migColorScheme = this.A04;
        C18P.A1I(viewInflate, migColorScheme);
        EP5 ep5 = new EP5(viewInflate);
        TextView textViewA0D = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b0f87);
        ep5.A01 = textViewA0D;
        AbstractC22355AkG.A16(textViewA0D, migColorScheme);
        ep5.A00 = (Switch) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0f88);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ep5;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A06.length;
    }
}
