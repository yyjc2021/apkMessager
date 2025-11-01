package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import java.util.Map;

/* renamed from: X.9Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196529Nv extends C1H4 {
    public static final E94 A0L = C21454ANi.A00;
    public FbUserSession A00;
    public C2CD A01;
    public C4ZN A02;
    public HV7 A03;
    public C6BA A04;
    public EnumC132026Jf A05;
    public PlayerOrigin A06;
    public InterfaceC44468KxA A07;
    public InterfaceC44468KxA A08;
    public InterfaceC22046Aei A09;
    public C113945We A0A;
    public InterfaceC22189AhI A0B;
    public C188738uz A0C;
    public E94 A0D;
    public C140766iF A0E;
    public String A0F;
    public Map A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C187728sQ(this, 44));
        C2JG c2jgA002 = C2JB.A00(c479229a, AZV.A00);
        C113945We c113945We = this.A0A;
        C140766iF c140766iF = this.A0E;
        C6BA c6ba = this.A04;
        Drawable drawable = null;
        VideoPlayerParams videoPlayerParams = (VideoPlayerParams) C187728sQ.A00(c479229a, this, new Object[]{c113945We, c140766iF, c6ba, null}, 46);
        boolean zA1U = AnonymousClass001.A1U(C187728sQ.A00(c479229a, this, new Object[]{c113945We, c6ba}, 45));
        C1282862g c1282862g = (C1282862g) C188018sx.A01(c479229a, this, new Object[]{this.A0B}, 29);
        C22546AnQ c22546AnQ = (C22546AnQ) C2J4.A00(c479229a, new HU8(12, c2jgA00, c479229a, this), new Object[]{this.A0D});
        C2JG c2jgA003 = C2JB.A00(c479229a, AZW.A00);
        ((AH4) c2jgA003.A00()).A00 = new AH5(c2jgA002, c113945We.A04, this, new HU8(8, c2jgA00, c479229a, this), videoPlayerParams.A0O);
        C2JG c2jgA004 = C2JB.A00(c479229a, AZU.A00);
        ((A7d) c2jgA004.A00()).A00 = new A7h(this, new HU8(9, c2jgA00, c479229a, this));
        C2JG c2jgA005 = C2JB.A00(c479229a, AZX.A00);
        ((KIC) c2jgA005.A00()).A00 = new C28503Dbt(this, c22546AnQ, videoPlayerParams.A0u);
        C2JG c2jgA006 = C2JB.A00(c479229a, new C188018sx(30, videoPlayerParams, this));
        C2JI.A00(c479229a, new HU8(c2jgA003, c2jgA004, c2jgA005, 11), new Object[]{videoPlayerParams, null});
        Uri uri = null;
        if (c1282862g != null) {
            drawable = c1282862g.A00;
            uri = c1282862g.A01;
        }
        VideoAttachment videoAttachment = c113945We.A00;
        return (C1GB) AbstractC165627oS.A13(new C21283AFm(drawable, uri, c479229a, c2jgA002, c2jgA00, c2jgA003, c2jgA004, c2jgA005, c2jgA006, videoPlayerParams, videoAttachment, this, zA1U), ZonePolicy.A0F);
    }
}
