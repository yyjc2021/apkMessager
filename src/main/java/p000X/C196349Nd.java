package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.BitSet;
import java.util.Map;

/* renamed from: X.9Nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196349Nd extends C1H4 {
    public static final CallerContext A08 = CallerContext.A0B("GifPhotoMessageComponent");
    public FbUserSession A00;
    public C6BA A01;
    public InterfaceC22177Ah5 A02;
    public InterfaceC22189AhI A03;
    public String A04;
    public String A05;
    public Map A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C6J9 c6j9 = (C6J9) C187728sQ.A00(c479229a, this, new Object[]{this.A05, this.A04}, 13);
        C1282862g c1282862g = (C1282862g) C188018sx.A01(c479229a, this, new Object[]{this.A03}, 19);
        Drawable drawable = c1282862g != null ? c1282862g.A00 : null;
        C9V6 c9v6 = new C9V6(2);
        C03R[] c03rArrA1Q = AbstractC165647oU.A1Q();
        C188268tz c188268tz = new C188268tz(c479229a.A06, new C188188tq());
        C188188tq c188188tq = c188268tz.A01;
        c188188tq.A05 = c9v6;
        BitSet bitSet = c188268tz.A02;
        bitSet.set(1);
        c188188tq.A03 = PlayerOrigin.A0I;
        bitSet.set(3);
        c188188tq.A02 = C6I3.A0B;
        c188188tq.A0F = true;
        bitSet.set(5);
        bitSet.set(2);
        c188188tq.A0C = null;
        bitSet.set(0);
        InterfaceC22177Ah5 interfaceC22177Ah5 = this.A02;
        c188188tq.A00 = interfaceC22177Ah5.getAspectRatio();
        bitSet.set(6);
        c188188tq.A04 = interfaceC22177Ah5;
        c188188tq.A01 = this.A01;
        c188268tz.A1R(drawable);
        c188188tq.A07 = c6j9;
        bitSet.set(4);
        return new C2YA(c188268tz.A2N(), c03rArrA1Q, null);
    }
}
