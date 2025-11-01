package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.font.FontAsset;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jzd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42220Jzd implements View.OnClickListener {
    public final FbUserSession A00;
    public final /* synthetic */ KDG A01;

    public ViewOnClickListenerC42220Jzd(FbUserSession fbUserSession, KDG kdg) {
        this.A01 = kdg;
        this.A00 = fbUserSession;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(1862231622);
        KDG kdg = this.A01;
        FbUserSession fbUserSession = this.A00;
        kdg.A0A.setFocusable(true);
        int i = kdg.A00;
        if (i == 1) {
            kdg.A00 = 3;
        } else if (i == 3) {
            kdg.A00 = 5;
        } else if (i == 5) {
            kdg.A00 = 1;
        }
        KDG.A00(fbUserSession, kdg);
        C40634JMc c40634JMc = kdg.A07;
        int i2 = kdg.A00;
        C42349K4c c42349K4cA01 = C41842JqN.A01(c40634JMc.A00);
        J60 j60 = c42349K4cA01.A1H;
        if (j60 != null) {
            String str = j60.A06;
            FontAsset fontAsset = j60.A04;
            float f = j60.A00;
            float f2 = j60.A02;
            float f3 = j60.A01;
            ImmutableList immutableList = j60.A05;
            C24750yX.A0H(str, 1, fontAsset);
            C24750yX.A0G(immutableList, 7);
            J60 j602 = new J60();
            j602.A06 = str;
            j602.A04 = fontAsset;
            j602.A00 = f;
            j602.A02 = f2;
            j602.A01 = f3;
            j602.A03 = i2;
            j602.A05 = immutableList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42349K4cA01.A1H = j602;
        }
        TextLayer textLayerA04 = C42041JuR.A04(c42349K4cA01.A11);
        if (textLayerA04 != null && textLayerA04.A06 != i2) {
            textLayerA04.A06 = i2;
            C41734Jmf.A00(textLayerA04, EnumC39833Ive.A02);
        }
        C0DX.A0B(-1214024121, iA05);
    }
}
