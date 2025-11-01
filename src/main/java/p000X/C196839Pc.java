package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196839Pc extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC90674Kz A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public C196839Pc() {
        super("SeenHeadsContainerWrapper");
    }

    public static C9J5 A05(C41681s6 c41681s6) {
        C196839Pc c196839Pc = new C196839Pc();
        C9J5 c9j5 = new C9J5(c196839Pc, c41681s6, 0, 0);
        c9j5.A03 = new String[]{"fbUserSession", "message", "readers", "renderImmediately", "threadViewSurface", "threadViewTheme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c9j5.A02 = bitSetA1D;
        c9j5.A01 = c196839Pc;
        c9j5.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9j5;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A00;
        AbstractC90674Kz abstractC90674Kz = this.A01;
        Message message = this.A03;
        ImmutableList immutableList = this.A04;
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        boolean z = this.A05;
        C18Q.A0J(0, c41681s6, fbUserSession, abstractC90674Kz, message);
        AbstractC93754aD.A1M(immutableList, interfaceC187048r6);
        float fA00 = c41681s6.A0E.A00(View.MeasureSpec.getSize(i));
        int size = immutableList.size();
        float f = fA00 - 24.0f;
        if (size > Math.min((int) (f / 20.0f), 9)) {
            size = Math.min((int) (((f - 60.0f) - 4.0f) / 20.0f), 9);
        }
        return new C9OT(fbUserSession, abstractC90674Kz, interfaceC187048r6, message, immutableList, size, z);
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A03, this.A04, Boolean.valueOf(this.A05), this.A01, this.A02};
    }
}
