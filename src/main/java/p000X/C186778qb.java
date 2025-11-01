package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qb */
/* loaded from: classes5.dex */
public final class C186778qb extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f461$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186778qb(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(0);
        this.f461$t = i;
        this.A02 = obj;
        this.A04 = obj2;
        this.A03 = obj3;
        this.A01 = obj4;
        this.A00 = obj5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C1282862g c1282862gB3z;
        switch (this.f461$t) {
            case 0:
                C168827uu c168827uu = (C168827uu) this.A01;
                C1512972b c1512972b = (C1512972b) this.A04;
                long jA0w = c1512972b.A01.A0w();
                C72W c72w = c1512972b.A07;
                C168827uu.A00(c168827uu, c72w != null ? c72w.A06 : null, null, jA0w, 8L, 1L, false);
                C1512972b.A0A(c1512972b, EnumC25928CKa.A0B, (C166767qn) this.A02, (C168847uw) this.A00, EnumC170477xf.A04, new C22532AnB(23, this.A03, c1512972b));
                break;
            case 1:
                ((C121635o5) ((C119645kW) this.A04).A03.A00.get()).A02((FbUserSession) this.A01, (InterfaceC21941Ad0) this.A02, (InterstitialTrigger) this.A03, (WeakReference) this.A00);
                break;
            case 2:
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                C140626hx c140626hx = (C140626hx) this.A04;
                return new AN8(fbUserSession, (InterfaceC21904AcO) this.A00, (C7t9) this.A03, c140626hx.Af7(), (InterfaceC22151Agb) AbstractC165607oQ.A14(this.A01), c140626hx.AyX(), c140626hx.BDt());
            default:
                final C1728385h c1728385h = (C1728385h) this.A04;
                final C41681s6 c41681s6 = ((C479229a) this.A02).A06;
                InterfaceC22189AhI interfaceC22189AhI = c1728385h.A0F;
                final String str = c1728385h.A0O;
                final String str2 = c1728385h.A0P;
                final C08Q c08q = c1728385h.A0T;
                final Photo photo = c1728385h.A0E;
                final FbUserSession fbUserSession2 = c1728385h.A02;
                final InterfaceC22180Ah9 interfaceC22180Ah9 = c1728385h.A09;
                final Long l = c1728385h.A0M;
                final C2JG c2jg = (C2JG) this.A00;
                final C1729485t c1729485t = (C1729485t) ((C2JG) this.A01).A00();
                final C2JG c2jg2 = (C2JG) this.A03;
                Integer num = photo.A0K ? C0RG.A01 : photo.A0C != null ? C0RG.A0N : C0RG.A00;
                if (interfaceC22189AhI != null) {
                    Context context = c41681s6.A0C;
                    C24750yX.A0C(context);
                    c1282862gB3z = interfaceC22189AhI.B3z(context, num);
                } else {
                    c1282862gB3z = null;
                }
                if (((Boolean) c2jg.A00()).booleanValue() && c1282862gB3z != null && c1282862gB3z.A06 != null && c1282862gB3z.A00 != null) {
                    return null;
                }
                final C1282862g c1282862g = c1282862gB3z;
                return new AbstractC36459HTy() { // from class: X.85u
                    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
                    public void C4k(Drawable drawable, Throwable th, long j) {
                        InterfaceC22180Ah9 interfaceC22180Ah92;
                        long jLongValue;
                        EnumC1728985n enumC1728985n;
                        if (c1728385h.A0c) {
                            C2JG c2jg3 = c2jg;
                            C2JG c2jg4 = c2jg2;
                            c2jg3.A01();
                            c2jg4.A01();
                        }
                        String str3 = str;
                        if (str3 != null) {
                            C273418w.A0C(AnonymousClass861.A00).markerEnd(5512460, str3.hashCode(), (short) 3);
                        }
                        Long l2 = l;
                        if (l2 != null) {
                            C1282862g c1282862g2 = c1282862g;
                            if (c1282862g2 == null || c1282862g2.A06 == null || c1282862g2.A00 == null) {
                                boolean zA1X = C18N.A1X(C1CO.A03(), 72340525008885134L);
                                interfaceC22180Ah92 = interfaceC22180Ah9;
                                if (zA1X) {
                                    if (interfaceC22180Ah92 == null) {
                                        return;
                                    }
                                    jLongValue = l2.longValue();
                                    enumC1728985n = EnumC1728985n.A04;
                                } else {
                                    if (interfaceC22180Ah92 == null) {
                                        return;
                                    }
                                    jLongValue = l2.longValue();
                                    enumC1728985n = EnumC1728985n.A03;
                                }
                            } else {
                                interfaceC22180Ah92 = interfaceC22180Ah9;
                                if (interfaceC22180Ah92 == null) {
                                    return;
                                }
                                jLongValue = l2.longValue();
                                enumC1728985n = EnumC1728985n.A06;
                            }
                            interfaceC22180Ah92.DIV(enumC1728985n, jLongValue, false);
                        }
                    }

                    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
                    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
                        C1728385h c1728385h2;
                        InterfaceC22192AhL interfaceC22192AhL;
                        InterfaceC22180Ah9 interfaceC22180Ah92;
                        C112675Pv c112675Pv;
                        Bitmap bitmap;
                        Object c112675Pv2;
                        Object obj;
                        Map mapAnh;
                        C1729485t c1729485t2 = c1729485t;
                        if (c1729485t2 != null) {
                            C41681s6 c41681s62 = c41681s6;
                            Object obj2 = null;
                            if (c4lf != null && (mapAnh = c4lf.Anh()) != null) {
                                obj2 = mapAnh.get("uri_source");
                            }
                            if ((obj2 instanceof Uri) && obj2 != null) {
                                AtomicReference atomicReference = c1729485t2.A00;
                                C03R c03r = (C03R) atomicReference.get();
                                if (c03r == null || (obj = c03r.first) == null || !obj.equals(obj2)) {
                                    if (drawable instanceof BitmapDrawable) {
                                        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
                                        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                                        Bitmap bitmap2 = bitmapDrawable.getBitmap();
                                        Bitmap.Config config = bitmapDrawable.getBitmap().getConfig();
                                        if (config == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        c112675Pv2 = new BitmapDrawable(resourcesA09, bitmap2.copy(config, false));
                                    } else if ((drawable instanceof C112675Pv) && (bitmap = (c112675Pv = (C112675Pv) drawable).A03) != null) {
                                        Resources resourcesA092 = AbstractC165607oQ.A09(c41681s62);
                                        Bitmap.Config config2 = bitmap.getConfig();
                                        if (config2 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        c112675Pv2 = new C112675Pv(resourcesA092, bitmap.copy(config2, false), c112675Pv.A04, c112675Pv.A01);
                                    }
                                    atomicReference.set(C18N.A17(obj2, c112675Pv2));
                                }
                            }
                        }
                        String str3 = str;
                        if (str3 != null && str3.length() != 0) {
                            C08Q c08q2 = c08q;
                            if (c08q2 != null) {
                                c08q2.invoke(str3, str2, false, null);
                            }
                            ((QuickPerformanceLogger) AnonymousClass861.A00.A00.get()).markerEnd(5512460, str3.hashCode(), (short) 2);
                        }
                        Long l2 = l;
                        if (l2 != null && (interfaceC22180Ah92 = interfaceC22180Ah9) != null) {
                            interfaceC22180Ah92.DIV(EnumC1728985n.A05, l2.longValue(), false);
                        }
                        if (!AbstractC23750vr.A07(5, 6).contains(Integer.valueOf(i)) || (interfaceC22192AhL = (c1728385h2 = c1728385h).A0H) == null) {
                            return;
                        }
                        interfaceC22192AhL.BjN(C1728385h.A0h, photo, c1728385h2.A0N);
                    }
                };
        }
        return C0Es.A00;
    }
}
