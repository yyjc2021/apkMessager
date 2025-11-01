package p000X;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;

/* renamed from: X.EOs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30468EOs extends C4K7 {
    public List A00 = ImmutableList.m410of();

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C34220GDd c34220GDd = (C34220GDd) this.A00.get(i);
        FFa fFa = (FFa) c44c.A0I;
        Integer numA00 = c34220GDd.A00();
        Integer num = C0RG.A01;
        String string = numA00 == num ? fFa.getContext().getString(2132034353) : c34220GDd.A01;
        if (string != null) {
            fFa.A03.setText(string);
        }
        Long l = c34220GDd.A00;
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue != 0) {
                fFa.A02.setText(StringLocaleUtil.A00("%s %s", fFa.getContext().getString(numA00 == num ? 2132023665 : 2132023666), DateFormat.getDateInstance().format(new Date(jLongValue))));
            }
        }
        fFa.A01.setText(c34220GDd.A02);
        fFa.A01.setTextIsSelectable(true);
        if (c34220GDd.A03) {
            fFa.A00.setVisibility(0);
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        List list = C44C.A0J;
        FFa fFa = new FFa(viewGroup.getContext());
        fFa.A04 = AbstractC22352AkD.A0J(fFa.getContext(), 66203);
        fFa.A05 = C271818c.A00(16710);
        fFa.A0E(C01932._name_removed__res_0x7f1e07b4);
        fFa.setOrientation(1);
        fFa.A03 = ECG.A08(fFa, R.id._name_removed__res_0x7f0b0a18);
        fFa.A02 = ECG.A08(fFa, R.id._name_removed__res_0x7f0b0a17);
        fFa.A01 = ECG.A08(fFa, R.id._name_removed__res_0x7f0b0a16);
        fFa.A00 = (ImageView) AbstractC07540Bh.A02(fFa, R.id._name_removed__res_0x7f0b0a14);
        fFa.A03.setTextColor(((MigColorScheme) ECG.A0t(fFa.A04)).BCO());
        ECG.A1B(fFa.A02, (MigColorScheme) ECG.A0t(fFa.A04));
        AbstractC22355AkG.A16(fFa.A01, (MigColorScheme) ECG.A0t(fFa.A04));
        AbstractC165617oR.A11(fFa.A01, ((MigColorScheme) ECG.A0t(fFa.A04)).AlR());
        fFa.A00.setImageDrawable(((C45761zk) ECG.A0t(fFa.A05)).A0A(EnumC34131dQ.A73, C0BV.A01(((MigColorScheme) ECG.A0t(fFa.A04)).BHB()) ? -1 : -16777216));
        fFa.A00.setVisibility(4);
        return new EP3(fFa);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A00.size();
    }
}
