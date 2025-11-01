package p000X;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196729Or extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35446GsQ A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C196729Or() {
        super("MixedMediaPreviewComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String strLocaleSafe;
        C2F8 c2f8A01;
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A00;
        C35446GsQ c35446GsQ = this.A01;
        MigColorScheme migColorSchemeA00 = this.A02;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(c35446GsQ, 2);
        AbstractC272018e.A05(99806);
        C36480HUx c36480HUx = (C36480HUx) C272118f.A01(101334);
        ImmutableList immutableList = c35446GsQ.A00;
        C24750yX.A0B(immutableList);
        if (migColorSchemeA00 == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        C24750yX.A0G(migColorSchemeA00, 3);
        C24750yX.A0G(c36480HUx, 4);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        int size = immutableList.size();
        if (size == zA0Q && AbstractC93734aB.A0r(immutableList, 0).A0R == C5VO.A0A) {
            MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, 0);
            C9PT c9pt = new C9PT();
            C195229Iv c195229Iv = new C195229Iv(c9pt, c41681s6, 0, 0);
            String[] strArr = {"colorScheme", "fbUserSession", "media"};
            c195229Iv.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
            c195229Iv.A02 = bitSetA1D;
            c195229Iv.A01 = c9pt;
            c195229Iv.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c9pt.A00 = fbUserSession;
            bitSetA1D.set(zA0Q ? 1 : 0);
            c9pt.A01 = migColorSchemeA00;
            bitSetA1D.set(0);
            c9pt.A02 = mediaResourceA0r;
            AbstractC93744aC.A1G(c195229Iv, bitSetA1D, strArr, 2, 3);
            C9PT c9pt2 = c195229Iv.A01;
            C24750yX.A0C(c9pt2);
            return c9pt2;
        }
        int i = 0;
        while (i < size && i < 4) {
            boolean zA1O = AnonymousClass001.A1O(i);
            boolean z = true;
            int i2 = size - (zA0Q ? 1 : 0);
            if (i != i2 && i != 3) {
                z = false;
            }
            MediaResource mediaResource = (MediaResource) immutableList.get(i);
            String quantityString = (size <= 4 || !(i == i2 || i == 3)) ? null : AbstractC165607oQ.A09(c41681s6).getQuantityString(R.plurals._name_removed__res_0x7f120009, size - 4, AnonymousClass001.A1Z(size - 4));
            MediaResource mediaResourceA0r2 = AbstractC93734aB.A0r(immutableList, i);
            C5VO c5vo = mediaResourceA0r2.A0R;
            if (c5vo == C5VO.A0I) {
                strLocaleSafe = c36480HUx.A00(mediaResourceA0r2.A00());
            } else if (c5vo == C5VO.A04) {
                long seconds = TimeUnit.MILLISECONDS.toSeconds(mediaResourceA0r2.A08);
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d:%02d", Long.valueOf(TimeUnit.SECONDS.toMinutes(seconds)), Long.valueOf(seconds % 60));
                C24750yX.A0C(strLocaleSafe);
            } else {
                strLocaleSafe = c5vo == C5VO.A03 ? "GIF" : null;
            }
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A0p(80.0f);
            anonymousClass273A012.A0a(80.0f);
            anonymousClass273A012.A2V();
            anonymousClass273A012.A1t(AnonymousClass277.START, zA1O ? 0 : A0H.A02);
            anonymousClass273A012.A1t(AnonymousClass277.END, z ? 0 : A0H.A02);
            C5VO c5vo2 = mediaResource.A0R;
            C5VO c5vo3 = C5VO.A04;
            if (c5vo2 == c5vo3) {
                c2f8A01 = C2F8.A00(C01892.audio_preview);
            } else {
                Uri uri = mediaResource.A0F;
                if (uri == null) {
                    uri = mediaResource.A0G;
                }
                c2f8A01 = C2F8.A01(uri);
            }
            C2CD c2cdA04 = c2f8A01.A04();
            C53E c53eA06 = C53C.A06(c41681s6);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A02(C01892.external_share_image_placeholder);
            c53gA0E.A0J = zA0Q;
            c53gA0E.A05 = c5vo2 == c5vo3 ? new PorterDuffColorFilter(migColorSchemeA00.B7P(), PorterDuff.Mode.SRC_IN) : null;
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            c53eA06.A0p(80.0f);
            c53eA06.A0a(80.0f);
            c53eA06.A2G(zA0Q);
            c53eA06.A2S(C53Y.A01(c2cdA04));
            c53eA06.A2T(A0H.A03);
            if (c5vo2 == c5vo3) {
                c53eA06.A0z(A0H.A00);
            }
            C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6);
            c22594AoDA05.A2Y(c53eA06.A2N());
            c22594AoDA05.A2R(18.0f);
            c22594AoDA05.A2S(migColorSchemeA00.BHB());
            c22594AoDA05.A2P();
            anonymousClass273A012.A2P(c22594AoDA05.A2N());
            C1GB c1gb = null;
            if (quantityString != null) {
                C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o.A2q(quantityString);
                c2heA0o.A2Z();
                c2heA0o.A2T();
                c2heA0o.A2p(migColorSchemeA00);
                c2heA0o.A2R();
                c2heA0o.A0R();
                c2heA0o.A1o(A0H.A04);
                c1gbA2N = c2heA0o.A2N();
            } else {
                c1gbA2N = null;
            }
            anonymousClass273A012.A2P(c1gbA2N);
            if (strLocaleSafe != null) {
                C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o2.A2q(strLocaleSafe);
                c2heA0o2.A2Z();
                c2heA0o2.A2n(c5vo2 == c5vo3 ? C29V.A09 : C29V.A0G);
                c2heA0o2.A2p(migColorSchemeA00);
                c2heA0o2.A0R();
                c2heA0o2.A0H();
                c2heA0o2.A0z(A0H.A01);
                AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A013.A2S(A0H.A05);
                anonymousClass273A013.A0J();
                anonymousClass273A013.A2P(c2heA0o2.A2N());
                c1gb = anonymousClass273A013.A00;
            }
            anonymousClass273A012.A2P(c1gb);
            anonymousClass273A01.A2O(anonymousClass273A012);
            anonymousClass273A01.A0u(A0H.A00);
            i++;
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
