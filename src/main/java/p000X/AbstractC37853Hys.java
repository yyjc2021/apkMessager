package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hys */
/* loaded from: classes8.dex */
public abstract class AbstractC37853Hys extends K5N {
    public Resources A00;
    public InterfaceC90034Hy A01;
    public C08060Dl A02;
    public C08060Dl A03;
    public InterfaceC90384Js A04;
    public InterfaceC88864Cj A05;
    public InterfaceC163537kc A06;
    public C2CD A07;
    public C2CD A08;
    public Set A09;
    public boolean A0A;
    public C2CD[] A0B;
    public K7U A0C;

    /* JADX WARN: Multi-variable type inference failed */
    public static C111675Lk A00(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof C111675Lk) {
            return (C111675Lk) drawable;
        }
        if (drawable instanceof InterfaceC111635Lg) {
            return A00(((InterfaceC111635Lg) drawable).AkZ());
        }
        if (!(drawable instanceof HTi)) {
            return null;
        }
        HTi hTi = (HTi) drawable;
        int length = hTi.A04.length;
        for (int i = 0; i < length; i++) {
            C111675Lk c111675LkA00 = A00(hTi.A02(i));
            if (c111675LkA00 != null) {
                return c111675LkA00;
            }
        }
        return null;
    }

    private void A01(C4LQ c4lq) {
        C111675Lk c111675LkA00;
        if (this.A0A) {
            if (super.A00 == null) {
                C37126Hix c37126Hix = new C37126Hix();
                C37857Hyw c37857Hyw = new C37857Hyw();
                c37857Hyw.A01 = c37126Hix;
                c37857Hyw.A00 = -1L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A0H(c37857Hyw);
                A0G(c37126Hix);
            }
            Drawable drawable = super.A00;
            if (drawable instanceof C37126Hix) {
                C37126Hix c37126Hix2 = (C37126Hix) drawable;
                String str = super.A08;
                if (str == null) {
                    str = "none";
                }
                c37126Hix2.A09 = str;
                c37126Hix2.invalidateSelf();
                HWS hws = super.A04;
                InterfaceC84623wX interfaceC84623wX = null;
                if (hws != null && (c111675LkA00 = A00(hws.A05)) != null) {
                    interfaceC84623wX = c111675LkA00.A04;
                }
                c37126Hix2.A08 = interfaceC84623wX;
                String strA0L = A0L();
                if (strA0L != null) {
                    c37126Hix2.A0A.put("cc", strA0L);
                }
                if (c4lq != null) {
                    int width = c4lq.getWidth();
                    int height = c4lq.getHeight();
                    c37126Hix2.A06 = width;
                    c37126Hix2.A00 = height;
                    c37126Hix2.invalidateSelf();
                    c37126Hix2.A01 = c4lq.getSizeInBytes();
                    return;
                }
                c37126Hix2.A06 = -1;
                c37126Hix2.A00 = -1;
                c37126Hix2.A01 = -1;
                c37126Hix2.A0A = AnonymousClass001.A0w();
                c37126Hix2.A09 = "none";
                c37126Hix2.invalidateSelf();
                c37126Hix2.A07 = -1L;
                c37126Hix2.invalidateSelf();
            }
        }
    }

    @Override // p000X.K5N
    public C4AG A0E() {
        if (C2B6.A04()) {
            C2B6.A03("PipelineDraweeController#getDataSource");
        }
        C4AG c4ag = (C4AG) this.A04.get();
        if (C2B6.A04()) {
            C2B6.A02();
        }
        return c4ag;
    }

    public Drawable A0K(C2D2 c2d2) {
        Drawable drawableAK8;
        try {
            if (C2B6.A04()) {
                C2B6.A03("PipelineDraweeController#createDrawable");
            }
            C0CO.A04(C2D2.A06(c2d2));
            C4LQ c4lq = (C4LQ) c2d2.A09();
            A01(c4lq);
            C08060Dl c08060Dl = this.A02;
            if (c08060Dl != null) {
                Iterator<E> it = c08060Dl.iterator();
                while (it.hasNext()) {
                    InterfaceC163537kc interfaceC163537kc = (InterfaceC163537kc) it.next();
                    if (interfaceC163537kc.DEH(c4lq) && (drawableAK8 = interfaceC163537kc.AK8(c4lq)) != null) {
                        break;
                    }
                }
                drawableAK8 = null;
            } else {
                drawableAK8 = null;
            }
            if (drawableAK8 == null) {
                C08060Dl c08060Dl2 = this.A03;
                if (c08060Dl2 != null) {
                    Iterator<E> it2 = c08060Dl2.iterator();
                    while (it2.hasNext()) {
                        InterfaceC163537kc interfaceC163537kc2 = (InterfaceC163537kc) it2.next();
                        if (interfaceC163537kc2.DEH(c4lq) && (drawableAK8 = interfaceC163537kc2.AK8(c4lq)) != null) {
                            break;
                        }
                    }
                    drawableAK8 = null;
                    if (drawableAK8 == null && (drawableAK8 = this.A06.AK8(c4lq)) == null) {
                        throw AnonymousClass001.A0q(AnonymousClass001.A0Z(c4lq, "Unrecognized image class: ", AnonymousClass001.A0k()));
                    }
                } else {
                    drawableAK8 = null;
                    if (drawableAK8 == null) {
                        throw AnonymousClass001.A0q(AnonymousClass001.A0Z(c4lq, "Unrecognized image class: ", AnonymousClass001.A0k()));
                    }
                }
            }
            if (C2B6.A04()) {
                C2B6.A02();
            }
            return drawableAK8;
        } catch (Throwable th) {
            C2B6.A01();
            throw th;
        }
    }

    public String A0L() {
        Object obj = super.A07;
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public void A0M(InterfaceC90034Hy interfaceC90034Hy, C08060Dl c08060Dl, InterfaceC90384Js interfaceC90384Js, Object obj, String str) {
        if (C2B6.A04()) {
            C2B6.A03("PipelineDraweeController#initialize");
        }
        K5N.A0A(this, obj, str);
        super.A0A = false;
        this.A04 = interfaceC90384Js;
        A01(null);
        this.A01 = interfaceC90034Hy;
        this.A02 = c08060Dl;
        A01(null);
        if (C2B6.A04()) {
            C2B6.A02();
        }
    }

    public synchronized void A0N(AbstractC41776JnM abstractC41776JnM, InterfaceC44428KwW interfaceC44428KwW) {
        K7U k7u = this.A0C;
        if (k7u != null) {
            List list = k7u.A06;
            if (list != null) {
                list.clear();
            }
            k7u.A07 = false;
            C111745Lr c111745Lr = k7u.A03;
            if (c111745Lr != null) {
                C113455Tv c113455Tv = ((K5N) k7u.A01).A06;
                synchronized (c113455Tv) {
                    try {
                        c113455Tv.A00.remove(c111745Lr);
                    } finally {
                    }
                }
            }
            C2FD c2fd = k7u.A05;
            if (c2fd != null) {
                AbstractC37853Hys abstractC37853Hys = k7u.A01;
                synchronized (abstractC37853Hys) {
                    try {
                        Set set = abstractC37853Hys.A09;
                        if (set != null) {
                            set.remove(c2fd);
                        }
                    } finally {
                    }
                }
            }
            k7u.A04.A01();
        }
        if (interfaceC44428KwW != null) {
            K7U k7u2 = this.A0C;
            if (k7u2 == null) {
                AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
                k7u2 = new K7U();
                k7u2.A00 = awakeTimeSinceBootClock;
                k7u2.A01 = this;
                k7u2.A04 = new C54Z(C0RG.A0C);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0C = k7u2;
            }
            List copyOnWriteArrayList = k7u2.A06;
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList();
                k7u2.A06 = copyOnWriteArrayList;
            }
            copyOnWriteArrayList.add(interfaceC44428KwW);
            K7U k7u3 = this.A0C;
            k7u3.A07 = true;
            if (k7u3.A03 == null) {
                C0Js c0Js = k7u3.A00;
                C54Z c54z = k7u3.A04;
                C111745Lr c111745Lr2 = new C111745Lr();
                c111745Lr2.A00 = c0Js;
                c111745Lr2.A02 = c54z;
                c111745Lr2.A01 = k7u3;
                c111745Lr2.A03 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                k7u3.A03 = c111745Lr2;
            }
            IEC iec = k7u3.A02;
            if (iec == null) {
                C0Js c0Js2 = k7u3.A00;
                C54Z c54z2 = k7u3.A04;
                iec = new IEC();
                iec.A00 = c0Js2;
                iec.A01 = c54z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                k7u3.A02 = iec;
            }
            if (k7u3.A05 == null) {
                k7u3.A05 = new C2FD(iec);
            }
            C111745Lr c111745Lr3 = k7u3.A03;
            if (c111745Lr3 != null) {
                ((K5N) k7u3.A01).A06.A00(c111745Lr3);
            }
            C2FD c2fd2 = k7u3.A05;
            if (c2fd2 != null) {
                AbstractC37853Hys abstractC37853Hys2 = k7u3.A01;
                synchronized (abstractC37853Hys2) {
                    try {
                        Set setA0x = abstractC37853Hys2.A09;
                        if (setA0x == null) {
                            setA0x = AnonymousClass001.A0x();
                            abstractC37853Hys2.A09 = setA0x;
                        }
                        setA0x.add(c2fd2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        this.A07 = (C2CD) abstractC41776JnM.A02;
        this.A0B = (C2CD[]) abstractC41776JnM.A05;
        this.A08 = (C2CD) abstractC41776JnM.A03;
    }

    @Override // p000X.K5N, p000X.InterfaceC44505Kxn
    public void Czl(HWS hws) {
        super.Czl(hws);
        A01(null);
    }

    @Override // p000X.K5N
    public String toString() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        C82733sb.A00(c82733sbA00, super.toString(), "super");
        C82733sb.A00(c82733sbA00, this.A04, "dataSourceSupplier");
        return c82733sbA00.toString();
    }
}
