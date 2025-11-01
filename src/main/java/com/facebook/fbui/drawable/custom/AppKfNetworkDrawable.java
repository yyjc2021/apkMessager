package com.facebook.fbui.drawable.custom;

import android.content.res.Resources;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import java.io.IOException;
import java.util.concurrent.Executor;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p000X.AbstractC272018e;
import p000X.AbstractC45871zv;
import p000X.AbstractC481129z;
import p000X.C19p;
import p000X.C1BN;
import p000X.C272118f;
import p000X.C2DT;
import p000X.C480929v;
import p000X.C55F;
import p000X.C61612qq;
import p000X.InterfaceC90234Iy;

/* loaded from: classes4.dex */
public final class AppKfNetworkDrawable extends AbstractC45871zv {
    @Override // p000X.AbstractC45871zv
    public void A00(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        C480929v c480929v = (C480929v) AbstractC481129z.A00.A00.get();
        C2DT c2dt = (C2DT) C272118f.A01(32785);
        C61612qq c61612qq = (C61612qq) AbstractC272018e.A05(138);
        Executor executor = (Executor) C272118f.A01(16440);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(c480929v.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C55F c55f = new C55F(C1BN.A06(interfaceC90234Iy), c2dt, c61612qq, executor);
        c55f.inflate(resources, xmlPullParser, attributeSet);
        this.A00 = c55f;
        c55f.setCallback(this);
    }
}
