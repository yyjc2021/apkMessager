package p000X;

import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class FhD {
    public C44811xz A00;
    public GE7 A01;
    public ImmutableList.Builder A02;
    public Integer A03;
    public String A04;

    public void A01() {
        if (this instanceof C32165F3d) {
            C32165F3d c32165F3d = (C32165F3d) this;
            c32165F3d.A06 = true;
            c32165F3d.A01.A0F(c32165F3d.A00, new GnG(c32165F3d), c32165F3d.A04);
            return;
        }
        C32166F3e c32166F3e = (C32166F3e) this;
        c32166F3e.A0A = true;
        c32166F3e.A01.A0E(c32166F3e.A00, new GnD(c32166F3e), c32166F3e.A07, Long.MAX_VALUE);
    }

    public void A02() {
        if (!(this instanceof C32166F3e)) {
            C32165F3d c32165F3d = (C32165F3d) this;
            c32165F3d.A06 = true;
            c32165F3d.A01.A0G(c32165F3d.A00, null, c32165F3d.A04, c32165F3d.A03, 1);
            return;
        }
        C32166F3e c32166F3e = (C32166F3e) this;
        c32166F3e.A0A = true;
        if (c32166F3e.A09 || !c32166F3e.A03.A03()) {
            c32166F3e.A09 = false;
            C33900Fxp c33900Fxp = c32166F3e.A04;
            ImmutableList immutableListA01 = C1C4.A01(((FhD) c32166F3e).A02);
            EWF ewf = c33900Fxp.A00;
            List list = ewf.A0I;
            list.clear();
            list.addAll(immutableListA01);
            ewf.A0F.A06(new HB0(ewf));
            if (!c32166F3e.A08) {
                c32166F3e.A03.A02();
                return;
            }
            C41331rM c41331rM = c32166F3e.A01;
            String str = c32166F3e.A07;
            Long l = c32166F3e.A06;
            c41331rM.A0E(c32166F3e.A00, new GnE(c32166F3e), str, l != null ? l.longValue() : Long.MAX_VALUE);
        }
    }

    public boolean A03() {
        if (this instanceof C32165F3d) {
            return ((C32165F3d) this).A05;
        }
        C32166F3e c32166F3e = (C32166F3e) this;
        return c32166F3e.A08 || c32166F3e.A03.A03();
    }

    public void A04(ImmutableList immutableList) {
        if (this instanceof C32166F3e) {
            ((C32166F3e) this).A0A = false;
        } else {
            ((C32165F3d) this).A06 = false;
        }
        Iterator<E> it = immutableList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            GE7 ge7 = this.A01;
            String str = this.A04;
            AnonymousClass575 anonymousClass575A03 = ge7.A03(this.A00, (MessageSearchThreadModel) next, this.A03, str, i);
            C24750yX.A0C(anonymousClass575A03);
            this.A02.add((Object) anonymousClass575A03);
            i = i2;
        }
    }
}
