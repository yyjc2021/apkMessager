package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.proxygen.TraceFieldType;
import java.util.Collections;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes8.dex */
public final class IV6 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53F A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Object A03;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = TraceFieldType.Uri)
    public List A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public IV6() {
        super("FrescoVitoSlideshowComponent");
        this.A05 = true;
        this.A04 = Collections.emptyList();
    }

    public static final void A05(Resources resources, Uri uri, ContextChain contextChain, Hz3 hz3, C53F c53f, Object obj) {
        C1075053c.A01().ATM(null, contextChain, null, hz3.A07(), C1075053c.A03().A03(resources, null, null, null, c53f, C5LL.A01(uri, null), obj, false), null, null, obj);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38719IWi();
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C38719IWi c38719IWi = (C38719IWi) AbstractC165617oR.A0K(c41681s6);
        Hz3 hz3 = (Hz3) obj;
        List list = this.A04;
        int i = this.A01;
        int i2 = this.A00;
        boolean z = this.A05;
        C53F c53f = this.A02;
        Object obj2 = this.A03;
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        int i3 = c38719IWi.A00;
        Timer timer = c38719IWi.A01;
        boolean z2 = c38719IWi.A02;
        C18P.A1I(hz3, list);
        C24750yX.A0G(timer, 12);
        InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
        int i4 = hz3.A00 - 1;
        int length = ((HTi) hz3).A04.length;
        C7n7 c7n7 = (C7n7) hz3.A02((i4 + length) % length);
        if (c7n7 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC164557mNA01.Cmq(c7n7);
        C7n7 c7n72 = (C7n7) hz3.A02(hz3.A00);
        if (c7n72 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC164557mNA01.Cmq(c7n72);
        interfaceC164557mNA01.Cmq(hz3.A07());
        TimerTask timerTask = hz3.A01;
        if (timerTask != null) {
            timerTask.cancel();
        }
        hz3.A01 = null;
        HTj.A00(hz3);
        hz3.invalidateSelf();
        hz3.A00 = 0;
        ((HTj) hz3).A01 = i2;
        if (((HTj) hz3).A03 == 1) {
            ((HTj) hz3).A03 = 0;
        }
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
        A05(resourcesA0E, (Uri) list.get(AbstractC36435HSq.A0P(list, i3)), contextChain, hz3, c53f, obj2);
        hz3.A08();
        hz3.A05();
        int size = list.size();
        if (z) {
            if (z2) {
                return;
            }
            int i5 = (i3 + 1) % size;
            A05(resourcesA0E, (Uri) list.get(i5), contextChain, hz3, c53f, obj2);
            C43292KcM c43292KcM = new C43292KcM(AnonymousClass001.A09(), new RunnableC43169KaD(contextChain, hz3, c53f, c41681s6, obj2, list, new C0CN(), i5, size));
            hz3.A01 = c43292KcM;
            timer.scheduleAtFixedRate(c43292KcM, i, i + i2);
            return;
        }
        if (z2) {
            TimerTask timerTask2 = hz3.A01;
            if (timerTask2 != null) {
                timerTask2.cancel();
            }
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        Hz3 hz3 = (Hz3) obj;
        boolean zA0U = C24750yX.A0U(c41681s6, hz3);
        InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
        int i = hz3.A00 - 1;
        int length = ((HTi) hz3).A04.length;
        C7n7 c7n7 = (C7n7) hz3.A02((i + length) % length);
        if (c7n7 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC164557mNA01.Cmq(c7n7);
        C7n7 c7n72 = (C7n7) hz3.A02(hz3.A00);
        if (c7n72 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC164557mNA01.Cmq(c7n72);
        interfaceC164557mNA01.Cmq(hz3.A07());
        TimerTask timerTask = hz3.A01;
        if (timerTask != null) {
            timerTask.cancel();
        }
        hz3.A01 = null;
        HTj.A00(hz3);
        hz3.invalidateSelf();
        hz3.A00 = zA0U ? 1 : 0;
        if (c41681s6.A02 != null) {
            AbstractC22364AkP.A10(c41681s6, Boolean.valueOf(zA0U));
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38719IWi c38719IWi = (C38719IWi) abstractC64162vT;
        Timer timer = new Timer("Fresco Vito slideshow timer");
        c38719IWi.A00 = 0;
        c38719IWi.A01 = timer;
        c38719IWi.A02 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                IV6 iv6 = (IV6) c1gb;
                Object obj = this.A03;
                Object obj2 = iv6.A03;
                if (obj != null) {
                    if (obj.equals(obj2)) {
                    }
                } else if (obj2 != null) {
                    return false;
                }
                if (this.A00 == iv6.A00) {
                    C53F c53f = this.A02;
                    C53F c53f2 = iv6.A02;
                    if (c53f != null) {
                        if (!c53f.equals(c53f2)) {
                            return false;
                        }
                    } else if (c53f2 != null) {
                        return false;
                    }
                    if (this.A05 == iv6.A05 && this.A01 == iv6.A01) {
                        List list = this.A04;
                        List list2 = iv6.A04;
                        if (list != null) {
                            if (!list.equals(list2)) {
                                return false;
                            }
                        } else if (list2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public boolean isEqualivalentTreePropContainer(C41681s6 c41681s6, C41681s6 c41681s62) {
        return c41681s6.A0L(ContextChain.class) != null ? c41681s6.A0L(ContextChain.class).equals(c41681s62.A0L(ContextChain.class)) : c41681s62.A0L(ContextChain.class) == null;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
        String strA00 = AnonymousClass000.A00(74);
        Drawable drawableAK9 = interfaceC164557mNA01.AK9(strA00);
        Drawable drawableAK92 = C1075053c.A01().AK9(strA00);
        Drawable drawableAK93 = C1075053c.A01().AK9(strA00);
        C18Q.A0W(drawableAK9, drawableAK92, drawableAK93);
        return new Hz3(new Drawable[]{drawableAK9, drawableAK92, drawableAK93}, -1);
    }
}
