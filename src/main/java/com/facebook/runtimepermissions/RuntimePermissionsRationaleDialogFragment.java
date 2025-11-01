package com.facebook.runtimepermissions;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.common.dextricks.DexStore;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC41929Jru;
import p000X.AbstractC48312Ay;
import p000X.AbstractC65092x8;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C37893Hzj;
import p000X.C41660JlJ;
import p000X.C41785JnV;
import p000X.C45661za;
import p000X.C5ER;
import p000X.DialogC37024HhJ;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.DialogInterfaceOnShowListenerC36994Hgi;
import p000X.ECF;
import p000X.JFF;
import p000X.JWH;
import p000X.L77;

/* loaded from: classes8.dex */
public class RuntimePermissionsRationaleDialogFragment extends AbstractC48312Ay {
    public Activity A00;
    public JWH A01;
    public C41785JnV A02;
    public RequestPermissionsConfig A03;
    public C41660JlJ A04;
    public Integer A05;
    public Integer A06;
    public String A07;
    public String[] A08;
    public JFF A09;
    public Integer A0A;
    public Integer A0B;
    public boolean A0C;
    public final C0M4 A0D = C271818c.A00(65574);
    public final L77 A0E = (L77) C272118f.A01(65777);

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A06(LinearLayout linearLayout, CharSequence charSequence) {
        int i;
        LayoutInflater layoutInflater = this.A00.getLayoutInflater();
        RequestPermissionsConfig requestPermissionsConfig = this.A03;
        if (requestPermissionsConfig != null) {
            int i2 = requestPermissionsConfig.A01;
            i = C01932._name_removed__res_0x7f1e0107;
            if (i2 != 1) {
                i = C01932._name_removed__res_0x7f1e06e4;
            }
        }
        TextView textView = (TextView) ECF.A0C(layoutInflater, linearLayout, i);
        textView.setText(charSequence);
        linearLayout.addView(textView);
    }

    private String[] A08(Activity activity, String[] strArr) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (String str : strArr) {
            L77 l77 = this.A0E;
            if (!l77.A08(str) && !l77.A05(activity, str)) {
                arrayListA0t.add(str);
            }
        }
        return (String[]) arrayListA0t.toArray(new String[arrayListA0t.size()]);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01af  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Dialog A0y(Bundle bundle) {
        int i;
        Resources resources;
        int iA02;
        CharSequence charSequenceA0l;
        Window window;
        CharSequence[] charSequenceArr;
        C37893Hzj c37893Hzj = new C37893Hzj(new C5ER(getContext()), AbstractC41929Jru.A03(getContext()) ? 4 : 5);
        RequestPermissionsConfig requestPermissionsConfig = this.A03;
        String str = requestPermissionsConfig == null ? null : requestPermissionsConfig.A03;
        DialogInterfaceOnClickListenerC42096JvP dialogInterfaceOnClickListenerC42096JvPA00 = DialogInterfaceOnClickListenerC42096JvP.A00(this, 32);
        View viewA0C = ECF.A0C(this.A00.getLayoutInflater(), (ViewGroup) AbstractC22355AkG.A0B(this.A00), C01932._name_removed__res_0x7f1e06e5);
        LinearLayout linearLayout = (LinearLayout) viewA0C.findViewById(R.id._name_removed__res_0x7f0b136d);
        LayoutInflater layoutInflater = this.A00.getLayoutInflater();
        RequestPermissionsConfig requestPermissionsConfig2 = this.A03;
        if (requestPermissionsConfig2 != null) {
            int i2 = requestPermissionsConfig2.A01;
            i = C01932._name_removed__res_0x7f1e0108;
            if (i2 != 1) {
                i = C01932._name_removed__res_0x7f1e06e6;
            }
        }
        TextView textView = (TextView) layoutInflater.inflate(i, (ViewGroup) linearLayout, false);
        C0AH.A0I(textView, true);
        RequestPermissionsConfig requestPermissionsConfig3 = this.A03;
        if (requestPermissionsConfig3 == null || (strA0l = requestPermissionsConfig3.A04) == null) {
            String[] strArrA08 = A08(this.A00, this.A08);
            if (this.A02.A04(strArrA08).size() > 1) {
                resources = (Resources) this.A0D.get();
                iA02 = this.A06.intValue();
            } else if (strArrA08.length > 0) {
                resources = (Resources) this.A0D.get();
                iA02 = this.A02.A02(strArrA08[0]);
            } else {
                A0z();
            }
            String strA0l = AbstractC93744aC.A0l(resources, this.A07, iA02);
            textView.setText(strA0l);
        } else {
            textView.setText(strA0l);
        }
        linearLayout.addView(textView);
        RequestPermissionsConfig requestPermissionsConfig4 = this.A03;
        if (requestPermissionsConfig4 == null || (charSequenceArr = requestPermissionsConfig4.A0A) == null) {
            String[] strArrA082 = A08(this.A00, this.A08);
            if (this.A02.A04(strArrA082).size() > 1) {
                RequestPermissionsConfig requestPermissionsConfig5 = this.A03;
                if (requestPermissionsConfig5 != null) {
                    boolean z = requestPermissionsConfig5.A01 == 1;
                    charSequenceA0l = this.A04.A01((Resources) this.A0D.get(), this.A07, strArrA082, this.A05.intValue(), z);
                }
            } else {
                charSequenceA0l = AbstractC93744aC.A0l((Resources) this.A0D.get(), this.A07, this.A02.A01(strArrA082[0]));
            }
            A06(linearLayout, charSequenceA0l);
        } else if (requestPermissionsConfig4.A08) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(Arrays.asList(charSequenceArr));
            String[] strArrA083 = A08(this.A00, this.A08);
            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
            for (String str2 : strArrA083) {
                linkedHashSetA1B.add(C41785JnV.A00(str2));
            }
            String[] strArr = this.A08;
            LinkedHashSet linkedHashSetA1B2 = AbstractC165607oQ.A1B();
            for (String str3 : strArr) {
                linkedHashSetA1B2.add(C41785JnV.A00(str3));
            }
            Preconditions.checkArgument(linkedHashSetA1B2.size() == arrayListA0v.size());
            Iterator it = arrayListA0v.iterator();
            for (Object obj : linkedHashSetA1B2) {
                it.next();
                if (!linkedHashSetA1B.contains(obj)) {
                    it.remove();
                }
            }
            C41660JlJ c41660JlJ = this.A04;
            String str4 = this.A07;
            Resources resources2 = this.A00.getResources();
            int iIntValue = this.A05.intValue();
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A("");
            int size = linkedHashSetA1B.size();
            Preconditions.checkArgument(AnonymousClass001.A1P(arrayListA0v.size(), linkedHashSetA1B.size()));
            Iterator it2 = linkedHashSetA1B.iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                C41660JlJ.A00(spannableStringBuilderA0A, AbstractC93744aC.A0l(resources2, str4, c41660JlJ.A00.A03(AnonymousClass001.A0h(it2))), (String) arrayListA0v.get(i3), size, iIntValue, false);
                size--;
                i3++;
            }
            A06(linearLayout, spannableStringBuilderA0A);
        } else {
            for (CharSequence charSequence : charSequenceArr) {
                A06(linearLayout, charSequence);
            }
        }
        c37893Hzj.A09(viewA0C);
        c37893Hzj.A05(DialogInterfaceOnClickListenerC42096JvP.A00(this, 33), this.A0B.intValue());
        if (str == null) {
            c37893Hzj.A04(dialogInterfaceOnClickListenerC42096JvPA00, this.A0A.intValue());
        } else {
            c37893Hzj.A06(dialogInterfaceOnClickListenerC42096JvPA00, str);
        }
        DialogC37024HhJ dialogC37024HhJA00 = c37893Hzj.A00();
        RequestPermissionsConfig requestPermissionsConfig6 = this.A03;
        if (requestPermissionsConfig6 != null && requestPermissionsConfig6.A01 == 1) {
            dialogC37024HhJA00.setOnShowListener(new DialogInterfaceOnShowListenerC36994Hgi(requireContext(), 4));
        }
        RequestPermissionsConfig requestPermissionsConfig7 = this.A03;
        if (requestPermissionsConfig7 != null) {
            dialogC37024HhJA00.setCanceledOnTouchOutside(requestPermissionsConfig7.A05);
        }
        RequestPermissionsConfig requestPermissionsConfig8 = this.A03;
        if (requestPermissionsConfig8 != null && requestPermissionsConfig8.A06 && (window = dialogC37024HhJA00.getWindow()) != null) {
            window.addFlags(2);
            window.setDimAmount(0.7f);
        }
        return dialogC37024HhJA00;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        JWH jwh = this.A01;
        if (jwh != null) {
            jwh.A00();
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1012060842);
        super.onCreate(bundle);
        if (bundle != null) {
            this.A0C = true;
        }
        this.A09 = (JFF) AbstractC272018e.A05(115442);
        this.A05 = (Integer) AbstractC272018e.A05(115445);
        this.A0A = (Integer) AbstractC272018e.A05(115449);
        this.A0B = (Integer) AbstractC272018e.A05(115450);
        this.A02 = (C41785JnV) AbstractC272018e.A05(115441);
        this.A06 = (Integer) AbstractC272018e.A05(115446);
        this.A04 = (C41660JlJ) AbstractC272018e.A05(115440);
        this.A07 = AbstractC65092x8.A00(getContext(), (C02P) AbstractC93734aB.A11(), (C45661za) C272118f.A01(16709));
        Bundle bundleRequireArguments = requireArguments();
        this.A03 = (RequestPermissionsConfig) bundleRequireArguments.getParcelable(DexStore.CONFIG_FILENAME);
        this.A08 = bundleRequireArguments.getStringArray(AnonymousClass000.A00(143));
        Activity activityA1J = A1J();
        this.A00 = activityA1J;
        Preconditions.checkArgument(((this.A03 == null && this.A08 == null) || activityA1J == null) ? false : true);
        C0DX.A08(-1058983450, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1306284052);
        super.onResume();
        if (this.A0C) {
            A0z();
        }
        C0DX.A08(948348480, iA02);
    }
}
