package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.util.BitSet;

/* renamed from: X.94j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1922494j extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6T5 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A02;

    public C1922494j() {
        super("MessageHotLikeEmojiComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Integer num;
        int iA00;
        Drawable drawableB1h;
        FbUserSession fbUserSession = this.A00;
        C181488gO c181488gO = this.A02;
        C6T5 c6t5 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1I(fbUserSession, c181488gO);
        C8ZM c8zm = (C8ZM) C272118f.A01(67624);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        if (!c8zm.A00(message)) {
            throw AbstractC93744aC.A0V();
        }
        Context context = c41681s6.A0C;
        Resources resourcesA0F = C18N.A0F(context);
        if (c8zm.A00(message)) {
            String strA00 = C114085Wt.A00(message.A1B);
            if (strA00 == null) {
                throw AnonymousClass001.A0O();
            }
            int iHashCode = strA00.hashCode();
            if (iHashCode == -1078030475) {
                if (strA00.equals(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM)) {
                    num = C0RG.A0C;
                    float fA00 = C7BV.A00(num);
                    float fA002 = C7BV.A00(C0RG.A01);
                    iA00 = (int) (((((fA00 - fA002) / (C7BV.A00(C0RG.A0N) - fA002)) * (C7BV.A00(C0RG.A0C) - fA002)) + fA002) * resourcesA0F.getDimensionPixelSize(2132344944));
                }
                throw new IllegalArgumentException();
            }
            if (iHashCode == 102742843) {
                if (strA00.equals("large")) {
                    num = C0RG.A0N;
                    float fA003 = C7BV.A00(num);
                    float fA0022 = C7BV.A00(C0RG.A01);
                    iA00 = (int) (((((fA003 - fA0022) / (C7BV.A00(C0RG.A0N) - fA0022)) * (C7BV.A00(C0RG.A0C) - fA0022)) + fA0022) * resourcesA0F.getDimensionPixelSize(2132344944));
                }
                throw new IllegalArgumentException();
            }
            if (iHashCode == 109548807 && strA00.equals("small")) {
                num = C0RG.A01;
                float fA0032 = C7BV.A00(num);
                float fA00222 = C7BV.A00(C0RG.A01);
                iA00 = (int) (((((fA0032 - fA00222) / (C7BV.A00(C0RG.A0N) - fA00222)) * (C7BV.A00(C0RG.A0C) - fA00222)) + fA00222) * resourcesA0F.getDimensionPixelSize(2132344944));
            }
            throw new IllegalArgumentException();
        }
        iA00 = 0;
        if (c8zm.A01(c181488gO)) {
            drawableB1h = AbstractC165627oS.A0y(c8zm.A00).B1h(context, C82T.A02, AbstractC93734aB.A13(message));
        } else {
            drawableB1h = null;
        }
        C1922794m c1922794m = new C1922794m(c41681s6, new C1922894n());
        C1922894n c1922894n = c1922794m.A01;
        c1922894n.A04 = fbUserSession;
        BitSet bitSet = c1922794m.A02;
        bitSet.set(0);
        c1922894n.A03 = drawableB1h;
        c1922894n.A0A = AbstractC93734aB.A13(message);
        c1922894n.A05 = InterfaceC84623wX.A05;
        c1922894n.A08 = c181488gO;
        c1922894n.A06 = c6t5;
        c1922894n.A01 = iA00;
        c1922894n.A00 = iA00;
        AbstractC88894Cm.A01(bitSet, c1922794m.A03);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c1922794m.A0D();
        }
        return c1922894n;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
