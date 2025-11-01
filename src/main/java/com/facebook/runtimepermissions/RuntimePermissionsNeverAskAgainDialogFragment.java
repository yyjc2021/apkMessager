package com.facebook.runtimepermissions;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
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
import java.util.HashSet;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC41929Jru;
import p000X.AbstractC48312Ay;
import p000X.AbstractC65092x8;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C0DX;
import p000X.C18O;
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
import p000X.InterfaceC44534KyG;
import p000X.JFF;

/* loaded from: classes8.dex */
public class RuntimePermissionsNeverAskAgainDialogFragment extends AbstractC48312Ay {
    public Activity A00;
    public DialogC37024HhJ A01;
    public C41785JnV A02;
    public RequestPermissionsConfig A03;
    public C41660JlJ A04;
    public InterfaceC44534KyG A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public String A0A;
    public String[] A0B;
    public JFF A0C;
    public Integer A0D;
    public Integer A0E;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0012  */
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

    /* JADX WARN: Removed duplicated region for block: B:103:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00d3  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Dialog A0y(Bundle bundle) {
        int i;
        String strA0f;
        CharSequence charSequenceA0f;
        Window window;
        CharSequence[] charSequenceArr;
        C37893Hzj c37893Hzj = new C37893Hzj(new C5ER(getContext()), AbstractC41929Jru.A03(getContext()) ? 4 : 5);
        RequestPermissionsConfig requestPermissionsConfig = this.A03;
        String str = requestPermissionsConfig == null ? null : requestPermissionsConfig.A02;
        DialogInterfaceOnClickListenerC42096JvP dialogInterfaceOnClickListenerC42096JvPA00 = DialogInterfaceOnClickListenerC42096JvP.A00(this, 30);
        String str2 = requestPermissionsConfig != null ? requestPermissionsConfig.A03 : null;
        DialogInterfaceOnClickListenerC42096JvP dialogInterfaceOnClickListenerC42096JvPA002 = DialogInterfaceOnClickListenerC42096JvP.A00(this, 31);
        View viewInflate = this.A00.getLayoutInflater().inflate(C01932._name_removed__res_0x7f1e06e5, (ViewGroup) AbstractC22355AkG.A0B(this.A00), false);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id._name_removed__res_0x7f0b136d);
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
        RequestPermissionsConfig requestPermissionsConfig3 = this.A03;
        if (requestPermissionsConfig3 == null || (strA0f = requestPermissionsConfig3.A04) == null) {
            strA0f = C18O.A0f(this.A00, this.A0A, this.A02.A04(this.A0B).size() > 1 ? this.A09.intValue() : this.A02.A02(this.A0B[0]));
        }
        textView.setText(strA0f);
        linearLayout.addView(textView);
        RequestPermissionsConfig requestPermissionsConfig4 = this.A03;
        if (requestPermissionsConfig4 == null || (charSequenceArr = requestPermissionsConfig4.A0A) == null) {
            if (this.A02.A04(this.A0B).size() > 1) {
                RequestPermissionsConfig requestPermissionsConfig5 = this.A03;
                if (requestPermissionsConfig5 != null) {
                    boolean z = requestPermissionsConfig5.A01 == 1;
                    charSequenceA0f = this.A04.A01(this.A00.getResources(), this.A0A, this.A0B, this.A08.intValue(), z);
                }
            } else {
                charSequenceA0f = C18O.A0f(this.A00, this.A0A, this.A02.A01(this.A0B[0]));
            }
            A06(linearLayout, charSequenceA0f);
        } else {
            for (CharSequence charSequence : charSequenceArr) {
                A06(linearLayout, charSequence);
            }
        }
        RequestPermissionsConfig requestPermissionsConfig6 = this.A03;
        if (requestPermissionsConfig6 != null && requestPermissionsConfig6.A07) {
            Resources resources = this.A00.getResources();
            int iIntValue = this.A07.intValue();
            C41660JlJ c41660JlJ = this.A04;
            String[] strArr = this.A0B;
            Resources resources2 = this.A00.getResources();
            int iIntValue2 = this.A06.intValue();
            C41785JnV c41785JnV = c41660JlJ.A00;
            HashSet hashSetA04 = c41785JnV.A04(strArr);
            String[] strArr2 = (String[]) hashSetA04.toArray(new String[hashSetA04.size()]);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            int i3 = 0;
            while (true) {
                int length = strArr2.length;
                if (i3 >= length) {
                    break;
                }
                sbA0k.append(resources2.getString(c41785JnV.A03(strArr2[i3])));
                sbA0k.append(length - i3 > 2 ? ", " : length - i3 == 2 ? AbstractC10760Rg.A0k(" ", resources2.getString(iIntValue2), " ") : "");
                i3++;
            }
            A06(linearLayout, AbstractC93744aC.A0l(resources, sbA0k.toString(), iIntValue));
        }
        c37893Hzj.A09(viewInflate);
        if (str == null) {
            c37893Hzj.A05(dialogInterfaceOnClickListenerC42096JvPA00, this.A0E.intValue());
        } else {
            c37893Hzj.A08(dialogInterfaceOnClickListenerC42096JvPA00, str);
        }
        if (str2 == null) {
            c37893Hzj.A04(dialogInterfaceOnClickListenerC42096JvPA002, this.A0D.intValue());
        } else {
            c37893Hzj.A06(dialogInterfaceOnClickListenerC42096JvPA002, str2);
        }
        DialogC37024HhJ dialogC37024HhJA00 = c37893Hzj.A00();
        this.A01 = dialogC37024HhJA00;
        RequestPermissionsConfig requestPermissionsConfig7 = this.A03;
        if (requestPermissionsConfig7 != null && requestPermissionsConfig7.A01 == 1) {
            dialogC37024HhJA00.setOnShowListener(new DialogInterfaceOnShowListenerC36994Hgi(requireContext(), 4));
        }
        RequestPermissionsConfig requestPermissionsConfig8 = this.A03;
        if (requestPermissionsConfig8 != null) {
            this.A01.setCanceledOnTouchOutside(requestPermissionsConfig8.A05);
        }
        RequestPermissionsConfig requestPermissionsConfig9 = this.A03;
        if (requestPermissionsConfig9 != null && requestPermissionsConfig9.A06 && (window = this.A01.getWindow()) != null) {
            window.addFlags(2);
            window.setDimAmount(0.7f);
        }
        return this.A01;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        InterfaceC44534KyG interfaceC44534KyG = this.A05;
        if (interfaceC44534KyG != null) {
            interfaceC44534KyG.onCancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b7  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(1809882780);
        super.onCreate(bundle);
        this.A0C = (JFF) AbstractC272018e.A05(115442);
        this.A08 = (Integer) AbstractC272018e.A05(115445);
        this.A0E = (Integer) AbstractC272018e.A05(115448);
        this.A06 = (Integer) AbstractC272018e.A05(115443);
        this.A0D = (Integer) AbstractC272018e.A05(115447);
        this.A09 = (Integer) AbstractC272018e.A05(115446);
        this.A07 = (Integer) AbstractC272018e.A05(115444);
        this.A02 = (C41785JnV) AbstractC272018e.A05(115441);
        this.A04 = (C41660JlJ) AbstractC272018e.A05(115440);
        this.A0A = AbstractC65092x8.A00(getContext(), (C02P) AbstractC93734aB.A11(), (C45661za) C272118f.A01(16709));
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            i = -225708850;
        } else {
            this.A03 = (RequestPermissionsConfig) bundle2.getParcelable(DexStore.CONFIG_FILENAME);
            this.A0B = bundle2.getStringArray(AbstractC93724aA.A00(438));
            Activity activityA1J = A1J();
            this.A00 = activityA1J;
            if (this.A03 != null || this.A0B != null) {
                boolean z = activityA1J != null;
                Preconditions.checkArgument(z);
                i = 2005920392;
            }
        }
        C0DX.A08(i, iA02);
    }
}
