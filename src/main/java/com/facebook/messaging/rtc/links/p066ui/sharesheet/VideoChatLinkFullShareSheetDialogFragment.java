package com.facebook.messaging.rtc.links.p066ui.sharesheet;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.C0C4;
import p000X.C0DE;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C19p;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C37486Hre;
import p000X.C42396K5y;
import p000X.C43411vV;
import p000X.C48293Myk;
import p000X.C4MP;
import p000X.C51538Ov2;
import p000X.C51539Ov3;
import p000X.C53435QHe;
import p000X.C55009RWv;
import p000X.C78343kV;
import p000X.C78353kW;
import p000X.DialogC39082Ift;
import p000X.ECE;
import p000X.K60;
import p000X.QFB;
import p000X.QIo;
import p000X.QXK;
import p000X.RWu;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class VideoChatLinkFullShareSheetDialogFragment extends AbstractC48312Ay {
    public DialogC39082Ift A00;
    public QIo A01;
    public FbUserSession A02;

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String string = bundle2.getString("link");
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("VideoChatLinkFullShareSheetDialogFragment", "Create in-call share dialog for link [%s]", string);
        QFB qfb = new QFB(this);
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        try {
            Uri uriA04 = C0C4.A04(string);
            if (uriA04 != null) {
                C4MP c4mp = (C4MP) AbstractC272018e.A05(476);
                Context context = getContext();
                AbstractC272018e.A0F(c4mp);
                try {
                    QXK qxk = new QXK();
                    qxk.A05 = C271918d.A00(132475);
                    qxk.A00 = context;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    if (bundle2.getString("share_text") == null) {
                        throw C18N.A0k();
                    }
                    FbUserSession fbUserSession = this.A02;
                    if (fbUserSession == null) {
                        C24750yX.A0O("fbUserSession");
                        throw C0RU.createAndThrow();
                    }
                    String string2 = bundle2.getString("share_text");
                    C24750yX.A0F(string2);
                    String string3 = bundle2.getString(ECE.A00(600));
                    QXK.A00(qxk);
                    ArrayList arrayListA0u = AnonymousClass001.A0u(1);
                    arrayListA0u.add(LayoutInflater.from(qxk.A00).inflate(C01932._name_removed__res_0x7f1e0698, (ViewGroup) qxk.A03, false));
                    Context context2 = qxk.A00;
                    int iA01 = C0DE.A01(context2, R.attr.statusBarColor, context2.getColor(C01872._name_removed__res_0x7f18025b));
                    qxk.A01 = uriA04;
                    Preconditions.checkArgument(!AbstractC29281Ij.A0A(string2));
                    qxk.A07 = string2;
                    if (!AbstractC29281Ij.A0A(string3)) {
                        string2 = string3;
                    }
                    qxk.A08 = string2;
                    qxk.A06 = qfb;
                    DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(qxk.A00);
                    qxk.A04 = dialogC39082Ift;
                    K60 k60 = new K60();
                    C42396K5y c42396K5y = new C42396K5y();
                    c42396K5y.A00 = 0.75f;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    k60.A01 = c42396K5y;
                    k60.A00 = 0.75f;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    dialogC39082Ift.A09(k60);
                    C4MP c4mp2 = (C4MP) AbstractC272018e.A05(475);
                    Context context3 = qxk.A00;
                    Intent intent = QXK.A09;
                    AbstractC272018e.A0F(c4mp2);
                    C51538Ov2 c51538Ov2 = new C51538Ov2();
                    c51538Ov2.A04 = (C48293Myk) AbstractC272018e.A05(132475);
                    c51538Ov2.A06 = new RWu();
                    c51538Ov2.A02 = fbUserSession;
                    Preconditions.checkNotNull(context3);
                    c51538Ov2.A00 = context3;
                    Preconditions.checkNotNull(intent);
                    c51538Ov2.A01 = intent;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c51538Ov2.A03 = new C53435QHe(fbUserSession, qxk);
                    c51538Ov2.A06 = new C55009RWv();
                    C51539Ov3 c51539Ov3 = new C51539Ov3(c51538Ov2);
                    c51539Ov3.A01 = arrayListA0u;
                    c51539Ov3.A07();
                    QXK.A00(qxk);
                    qxk.A02.A03 = new C37486Hre(qxk, c51539Ov3, 1);
                    qxk.A03.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                    qxk.A03.setBackgroundColor(-1);
                    qxk.A03.A19(c51539Ov3);
                    qxk.A04.setContentView(qxk.A03);
                    Window window = qxk.A04.getWindow();
                    Preconditions.checkNotNull(window);
                    C43411vV.A02(window, iA01);
                    this.A00 = qxk.A04;
                    c78353kW.A05("VideoChatLinkFullShareSheetDialogFragment", "In-call share dialog for link [%s] created", uriA04);
                    DialogC39082Ift dialogC39082Ift2 = this.A00;
                    C24750yX.A0F(dialogC39082Ift2);
                    return dialogC39082Ift2;
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1763340158);
        super.onCreate(bundle);
        this.A02 = ((C19p) C272118f.A01(66011)).A05(this);
        C0DX.A08(-928938594, iA02);
    }
}
