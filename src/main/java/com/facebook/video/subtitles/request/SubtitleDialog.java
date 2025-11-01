package com.facebook.video.subtitles.request;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.orca.R$color.C01872;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC165627oS;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36439HSu;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0VB;
import p000X.C18N;
import p000X.C1D3;
import p000X.C206439qj;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C40866JVs;
import p000X.C41804Jnv;
import p000X.C43197Kaf;
import p000X.C4GG;
import p000X.C56522SCd;
import p000X.C85303yD;
import p000X.DialogInterfaceOnClickListenerC42083JvC;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.EnumC39775Iui;
import p000X.InterfaceC44537KyJ;
import p000X.J7A;
import p000X.J8V;
import p000X.JQI;
import p000X.JRC;
import p000X.JXT;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class SubtitleDialog extends AbstractC48312Ay {
    public DialogInterface.OnDismissListener A01;
    public FbUserSession A02;
    public C85303yD A03;
    public C56522SCd A04;
    public JQI A05;
    public JRC A06;
    public InterfaceC44537KyJ A07;
    public C206439qj A08;
    public final C273418w A0A = C273518x.A00(67284);
    public final C273418w A09 = C273518x.A00(16469);
    public int A00 = 1;

    /* JADX WARN: Removed duplicated region for block: B:133:0x0121 A[PHI: r2
      0x0121: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v9 java.lang.String) binds: [B:130:0x0117, B:132:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Dialog A0y(Bundle bundle) {
        String string;
        String strA0T;
        super.A0y(bundle);
        C40866JVs c40866JVs = (C40866JVs) AbstractC272018e.A05(115032);
        C1D3 c1d3 = (C1D3) C273418w.A0D(this.A09);
        C206439qj c206439qj = this.A08;
        if (c206439qj == null) {
            C24750yX.A0O("subtitleFixHelper");
            throw C0RU.createAndThrow();
        }
        String strA0t = C18N.A0t(requireContext(), 2132033634);
        C56522SCd c56522SCd = this.A04;
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            fbUserSession = null;
        }
        String strA00 = c40866JVs.A00(fbUserSession, c56522SCd);
        String strA03 = C24750yX.A03(c1d3.A04());
        C56522SCd c56522SCd2 = this.A04;
        ImmutableList immutableListA0Y = c56522SCd2 != null ? c56522SCd2.A0Y() : null;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (immutableListA0Y != null) {
            C4GG c4ggA0e = C18N.A0e(immutableListA0Y);
            while (c4ggA0e.hasNext()) {
                BaseModelWithTree baseModelWithTree = (BaseModelWithTree) c4ggA0e.next();
                AbstractC93754aD.A1J(baseModelWithTree);
                String strA0T2 = baseModelWithTree.A0T(-1097462182);
                if (strA0T2 == null || strA0T2.length() == 0 || (strA0T = baseModelWithTree.A0T(-958874724)) == null || strA0T.length() == 0) {
                    string = null;
                } else {
                    StringBuilder sbA0n = AnonymousClass001.A0n(strA0T);
                    String strA0T3 = baseModelWithTree.A0T(487553405);
                    if (((strA0T3 != null && strA0T3.length() != 0) || (strA0T3 = baseModelWithTree.A0T(-129427758)) != null) && strA0T3.length() != 0) {
                        sbA0n.append(' ');
                        sbA0n.append('(');
                        sbA0n.append(strA0T3);
                        sbA0n.append(')');
                    }
                    string = sbA0n.toString();
                }
                String strA0T4 = baseModelWithTree.A0T(-1097462182);
                if (strA0T4 != null && string != null) {
                    EnumC39775Iui enumC39775Iui = strA0T4.equals("asr") ? EnumC39775Iui.A02 : strA0T4.equals("off") ? EnumC39775Iui.A04 : EnumC39775Iui.A03;
                    J8V j8v = new J8V();
                    j8v.A00 = enumC39775Iui;
                    j8v.A02 = strA0T4;
                    j8v.A01 = string;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(j8v);
                }
            }
        }
        EnumC39775Iui enumC39775Iui2 = EnumC39775Iui.A04;
        String str = "off";
        J8V j8v2 = new J8V();
        j8v2.A00 = enumC39775Iui2;
        j8v2.A02 = "off";
        j8v2.A01 = strA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0t.add(j8v2);
        C56522SCd c56522SCd3 = this.A04;
        if (c56522SCd3 != null) {
            c56522SCd3.A0T(3355);
        }
        C273418w.A0G(c206439qj.A00);
        if (!C24750yX.areEqual(strA00, "off")) {
            str = "asr";
            if (C24750yX.areEqual(strA00, "asr")) {
                strA00 = str;
            }
        }
        C24750yX.A0G(strA00, 2);
        J7A j7a = new J7A();
        ArrayList arrayList = new ArrayList(arrayListA0t);
        j7a.A01 = arrayList;
        C43197Kaf c43197Kaf = new C43197Kaf();
        c43197Kaf.A01 = strA00;
        c43197Kaf.A00 = strA03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0VB.A02(arrayList, c43197Kaf);
        int size = arrayList.size();
        int i = size - 1;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            if (C24750yX.areEqual(((J8V) arrayList.get(i2)).A02, strA00)) {
                i = i2;
                break;
            }
            i2++;
        }
        j7a.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TextView textView = new TextView(getContext());
        textView.setText(2132033635);
        textView.setTextSize(20.0f);
        if (this.A00 == 4) {
            AbstractC36439HSu.A0z(requireContext(), textView, C01872._name_removed__res_0x7f1801ff);
        }
        C41804Jnv c41804Jnv = new C41804Jnv(getContext(), this.A00);
        JXT jxt = c41804Jnv.A01;
        jxt.A07 = textView;
        List list = j7a.A01;
        int size2 = list.size();
        String[] strArr = new String[size2];
        for (int i3 = 0; i3 < size2; i3++) {
            strArr[i3] = ((J8V) list.get(i3)).A01;
        }
        int i4 = j7a.A00;
        DialogInterfaceOnClickListenerC42083JvC dialogInterfaceOnClickListenerC42083JvC = new DialogInterfaceOnClickListenerC42083JvC(0, this, j7a, c40866JVs);
        jxt.A0L = strArr;
        jxt.A04 = dialogInterfaceOnClickListenerC42083JvC;
        jxt.A00 = i4;
        jxt.A0J = true;
        c41804Jnv.A04(DialogInterfaceOnClickListenerC42096JvP.A00(this, 39), 2132033633);
        return c41804Jnv.A00();
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        DialogInterface.OnDismissListener onDismissListener = this.A01;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-844521167);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA04 = AbstractC165627oS.A0L().A04(bundle);
        this.A02 = fbUserSessionA04;
        this.A06 = (JRC) AbstractC29061Hl.A06(fbUserSessionA04, 115034);
        this.A08 = (C206439qj) AbstractC272018e.A05(67283);
        C0DX.A08(2004528402, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-120921552);
        this.A05 = null;
        super.onDestroy();
        C0DX.A08(1364445043, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.A01;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }
}
