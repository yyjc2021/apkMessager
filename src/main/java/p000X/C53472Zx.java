package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.PathShape;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Executor;

/* renamed from: X.2Zx */
/* loaded from: classes2.dex */
public final class C53472Zx implements CallerContextable {
    public static final String __redex_internal_original_name = "UserTileDrawableController";
    public int A00;
    public int A01;
    public Context A02;
    public Drawable A03;
    public Drawable A04;
    public C4EB A05;
    public C2D2 A06;
    public C4AG A07;
    public C2CD A08;
    public C2CD A09;
    public InterfaceC76673fl A0A;
    public C53902ae A0B;
    public AnonymousClass465 A0C;
    public InterfaceC75973eI A0D;
    public EnumC53502a0 A0E;
    public C53512a1 A0F;
    public C53612aB A0G;
    public C53872ab A0H;
    public boolean A0I;
    public boolean A0J;
    public final C53892ad A0R;
    public final Resources A0S;
    public static final CallerContext A0V = CallerContext.A0A(C53472Zx.class, "profile_user_tile_view", "user_tile");
    public static final int A0U = Color.rgb(238, 238, 238);
    public final C51182Of A0Q = (C51182Of) C272118f.A01(16782);
    public final C0M4 A0O = new C271818c(16440);
    public final C0M4 A0M = new C271818c(65898);
    public final C02S A0L = (C02S) C272118f.A01(131140);
    public final C0M4 A0N = new C271818c(49258);
    public final C0M4 A0P = new C271818c(16806);
    public final C53882ac A0T = (C53882ac) AbstractC272018e.A08(null, null, 16804);
    public boolean A0K = true;

    public C53472Zx(C45U c45u) {
        this.A0A = c45u.BBz();
        Context contextA00 = FbInjector.A00();
        C49Y c49y = (C49Y) C28231Dh.A01((Context) AbstractC272018e.A08(null, null, 66026), 65619);
        Resources resources = contextA00.getResources();
        this.A0S = resources;
        this.A0R = new C53892ad(resources);
        this.A0B = new C53902ae(this);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        this.A0J = true;
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        C53912af c53912af = new C53912af();
        c53912af.A00 = new WeakReference(this);
        c1Dq.A05(c53912af, "com.facebook.orca.users.ACTION_USERS_UPDATED");
        this.A05 = c1Dq.A02();
    }

    public static void A00(Intent intent, C53472Zx c53472Zx) {
        if (c53472Zx.A0F == null || !intent.getParcelableArrayListExtra("updated_users").contains(c53472Zx.A0F.A02)) {
            return;
        }
        A02(c53472Zx);
    }

    public static void A01(C2CD c2cd, C53472Zx c53472Zx, boolean z) {
        C53512a1 c53512a1 = c53472Zx.A0F;
        boolean z2 = true;
        if (c53512a1 != null && c53472Zx.A01 != C51182Of.A00(c53512a1)) {
            z2 = false;
        }
        if (Objects.equal(c2cd, c53472Zx.A08) && z2) {
            return;
        }
        if (c2cd == null) {
            c53472Zx.A03();
            return;
        }
        if (!c53472Zx.A0I) {
            c53472Zx.A03();
        }
        c53472Zx.A09 = c2cd;
        c53472Zx.A08 = c2cd;
        C2F8 c2f8A02 = C2F8.A02(c2cd);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, c53472Zx.A0A, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (c53472Zx.A0L.A02 == C02P.A0Q) {
            c2f8A02.A0A = EnumC49252Fb.SMALL;
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            C24750yX.A0G(interfaceC90164IoA08, 0);
            if ((AbstractC53952aj.A00() && ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36313939898343377L)) || (AbstractC53952aj.A00 && ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36313939899719639L))) {
                C2CA c2ca = new C2CA();
                c2ca.A01(c2f8A02.A04);
                c2ca.A00(Bitmap.Config.RGB_565);
                c2f8A02.A04 = new C2C8(c2ca);
            }
        }
        C53512a1 c53512a12 = c53472Zx.A0F;
        C4AG c4agA00 = ((C53962ak) c53472Zx.A0M.get()).A00(fbUserSessionA06, A0V, c2f8A02.A04(), c53512a12 != null ? c53512a12.A02 : null);
        c53472Zx.A07 = c4agA00;
        c4agA00.DDv(new C4JS() { // from class: X.2am
            public final /* synthetic */ C2CD A00;
            public final /* synthetic */ C53472Zx A01;
            public final /* synthetic */ boolean A02;

            public C53982am(C2CD c2cd2, C53472Zx c53472Zx2, boolean z3) {
                c53472Zx = c53472Zx2;
                c2cd = c2cd2;
                z = z3;
            }

            @Override // p000X.C4JS
            public void A03(C4AG c4ag) {
                C2CD c2cd2;
                C53472Zx c53472Zx2 = c53472Zx;
                C2CD c2cd3 = c2cd;
                int i = C53472Zx.A0U;
                if (c4ag.BXc()) {
                    c53472Zx2.A07 = null;
                    c53472Zx2.A0H.A01();
                    C2D2 c2d2 = (C2D2) c4ag.BAr();
                    if (c2d2 == null || !(c2d2.A09() instanceof C2D5) || (c2cd2 = c53472Zx2.A09) == null || !c2cd3.equals(c2cd2)) {
                        C2D2.A04(c2d2);
                    } else {
                        c53472Zx2.A06 = c2d2;
                        C2D5 c2d5 = (C2D5) c2d2.A09();
                        ShapeDrawable shapeDrawable = (ShapeDrawable) c53472Zx2.A0C;
                        shapeDrawable.setShaderFactory(new C5EO(c2d5.A04, null));
                        shapeDrawable.setShape(shapeDrawable.getShape());
                        c53472Zx2.A01 = 0;
                        if (c53472Zx2.A0F != null) {
                            c53472Zx2.A0N.get();
                            Uri uri = c2cd3.A05;
                            Uri uri2 = C0CP.A00;
                            if ("res".equals(uri == null ? null : uri.getScheme())) {
                                c53472Zx2.A01 = C51182Of.A00(c53472Zx2.A0F);
                            }
                        }
                        int i2 = c53472Zx2.A01;
                        if (i2 != 0) {
                            c53472Zx2.A0C.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
                        } else {
                            c53472Zx2.A0C.setColorFilter(null);
                        }
                    }
                    InterfaceC75973eI interfaceC75973eI = c53472Zx2.A0D;
                    if (interfaceC75973eI != null) {
                        interfaceC75973eI.CdA();
                    }
                }
            }

            @Override // p000X.C4JS
            public void A04(C4AG c4ag) {
                C53512a1 c53512a13;
                C53472Zx c53472Zx2 = c53472Zx;
                boolean z3 = z;
                int i = C53472Zx.A0U;
                if (((ShapeDrawable) c53472Zx2.A0C).getShaderFactory() == null && z3 && (c53512a13 = c53472Zx2.A0F) != null) {
                    String str = c53512a13.A07;
                    if (Platform.stringIsNullOrEmpty(str)) {
                        return;
                    }
                    if (!c53472Zx2.A0H.A02(str)) {
                        C53472Zx.A01(C2CD.A00(c53472Zx2.A0Q.A02(c53472Zx2.A0F)), c53472Zx2, false);
                        return;
                    }
                    c53472Zx2.A08 = null;
                    C53512a1 c53512a14 = c53472Zx2.A0F;
                    if (c53512a14 != null && c53512a14.A06 == EnumC51172Oe.A0c) {
                        int iA00 = C51182Of.A00(c53512a14);
                        c53472Zx2.A01 = iA00;
                        C53872ab c53872ab = c53472Zx2.A0H;
                        c53872ab.A05 = true;
                        c53872ab.A00 = iA00;
                    }
                    InterfaceC75973eI interfaceC75973eI = c53472Zx2.A0D;
                    if (interfaceC75973eI != null) {
                        interfaceC75973eI.CdA();
                    }
                }
            }
        }, (Executor) c53472Zx2.A0O.get());
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(final C53472Zx c53472Zx) {
        InterfaceC76023eN interfaceC76023eN;
        ComponentsSystrace.A01("UserTileDrawableController:updateDrawable");
        EnumC53502a0 enumC53502a0 = c53472Zx.A0E;
        C53512a1 c53512a1 = c53472Zx.A0F;
        c53472Zx.A0E = c53512a1 != null ? c53512a1.A04 : null;
        EnumC51172Oe enumC51172Oe = c53512a1 != null ? c53512a1.A06 : EnumC51172Oe.A0T;
        ComponentsSystrace.A01("updateBadgeDrawable");
        C53882ac.A00(c53472Zx.A02, enumC51172Oe, c53472Zx.A0G, c53472Zx.A0R);
        ComponentsSystrace.A00();
        if (c53472Zx.A0E == EnumC53502a0.SMS_CONTACT) {
            String str = c53472Zx.A0F.A07;
            C53872ab c53872ab = c53472Zx.A0H;
            if (c53872ab.A03 != null) {
                boolean z = Objects.equal(c53872ab.A04, str);
                boolean zA1P = AnonymousClass001.A1P(c53472Zx.A01, C51182Of.A00(c53472Zx.A0F));
                if (enumC53502a0 != c53472Zx.A0E || !z || !zA1P || ((ShapeDrawable) c53472Zx.A0C).getShaderFactory() == null) {
                    ComponentsSystrace.A01("updateUserTile");
                    C53512a1 c53512a12 = c53472Zx.A0F;
                    if (c53512a12 == null || (interfaceC76023eN = c53512a12.A05) == null) {
                        C51182Of c51182Of = c53472Zx.A0Q;
                        int i = c53472Zx.A00;
                        A01(C2CD.A00(c51182Of.A03(c53512a12, i, i)), c53472Zx, true);
                    } else {
                        UserKey userKey = c53512a12.A02;
                        if (userKey != null) {
                            c53472Zx.A03();
                            C1E6.A0E(new C4LW() { // from class: X.6iA
                                @Override // p000X.C4LW
                                public void onFailure(Throwable th) {
                                    int i2 = C53472Zx.A0U;
                                    C18960nH.A05(C53472Zx.class, "Exception fetching uri from graphql request: ", th);
                                }

                                @Override // p000X.C4LW
                                public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                                    C53472Zx.A01(C2CD.A00((Uri) obj), this.A00, true);
                                }
                            }, interfaceC76023eN.ATr(userKey.f3830id), (Executor) c53472Zx.A0O.get());
                        }
                    }
                    ComponentsSystrace.A00();
                }
            }
        }
        ComponentsSystrace.A00();
    }

    public void A03() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, this.A0A, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        this.A08 = null;
        C4AG c4ag = this.A07;
        if (c4ag != null) {
            c4ag.AGF();
            this.A07 = null;
        }
        C2D2 c2d2 = this.A06;
        if (c2d2 != null) {
            c2d2.close();
            this.A06 = null;
        }
        Object obj = this.A0C;
        if (obj != null) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) obj;
            shapeDrawable.setShaderFactory(null);
            shapeDrawable.getPaint().setShader(null);
            shapeDrawable.setShape(shapeDrawable.getShape());
        }
        C53872ab c53872ab = this.A0H;
        if (c53872ab != null) {
            c53872ab.A01();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0048, code lost:
    
        r2.add(new java.lang.ref.WeakReference(r3));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04() {
        if (this.A0K) {
            this.A0K = false;
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, this.A0A, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (!this.A0J) {
                this.A05.DGl();
            }
            this.A0J = true;
            C53992an c53992an = (C53992an) this.A0P.get();
            C53902ae c53902ae = this.A0B;
            synchronized (c53992an) {
                LinkedList linkedList = c53992an.A00;
                Iterator it = linkedList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((WeakReference) it.next()).get() == c53902ae) {
                        break;
                    }
                }
            }
            A02(this);
        }
    }

    public void A05() {
        if (this.A0K) {
            return;
        }
        this.A0K = true;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, this.A0A, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!this.A0J) {
            this.A05.DGl();
        }
        this.A0J = true;
        C53992an c53992an = (C53992an) this.A0P.get();
        C53902ae c53902ae = this.A0B;
        synchronized (c53992an) {
            Iterator it = c53992an.A00.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == c53902ae) {
                    it.remove();
                }
            }
        }
        this.A08 = null;
        C4AG c4ag = this.A07;
        if (c4ag != null) {
            c4ag.AGF();
            this.A07 = null;
        }
        C2D2 c2d2 = this.A06;
        if (c2d2 != null) {
            c2d2.close();
            this.A06 = null;
        }
    }

    public void A06(int i) {
        if (i != 0) {
            C53612aB c53612aB = C53612aB.A0C;
            C53622aC c53622aC = new C53622aC();
            c53622aC.A01(this.A0G);
            c53622aC.A00 = i;
            this.A0G = new C53612aB(c53622aC);
            A02(this);
        }
    }

    public void A07(int i) {
        Preconditions.checkArgument(i > 0);
        if (this.A00 != i) {
            this.A00 = i;
            C53922ag c53922ag = (C53922ag) this.A0C;
            C53472Zx c53472Zx = c53922ag.A00;
            c53922ag.setIntrinsicWidth(c53472Zx.A00);
            c53922ag.setIntrinsicHeight(c53472Zx.A00);
            A02(this);
        }
    }

    public void A08(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC43441vY.A07, 0, 0);
        C53612aB c53612aB = new C53612aB(AbstractC121705oC.A00(context, typedArrayObtainStyledAttributes));
        typedArrayObtainStyledAttributes.recycle();
        A0A(context, null, c53612aB, null, 0);
    }

    public void A09(Context context, Path path, Drawable drawable, C53612aB c53612aB, C53872ab c53872ab, float f, int i, int i2, boolean z, boolean z2) {
        if (path != null && (f > 0.0f || z)) {
            throw AnonymousClass001.A0L("Setting a round rect radius or circle with custom path is not supported.");
        }
        this.A02 = context;
        this.A0C = new C53922ag(this, i2);
        this.A0I = z2;
        this.A03 = drawable;
        this.A0G = c53612aB;
        if (c53872ab == null) {
            C53872ab c53872ab2 = new C53872ab();
            this.A0H = c53872ab2;
            c53872ab2.A07.setColor(context.getColor(C01872._name_removed__res_0x7f1800e6));
            C53872ab c53872ab3 = this.A0H;
            c53872ab3.A07.setTextSize(C0CS.A05(context.getResources(), C01882._name_removed__res_0x7f1900c6));
            C53872ab.A00(c53872ab3);
            C53872ab c53872ab4 = this.A0H;
            c53872ab4.A01 = path;
            c53872ab4.invalidateSelf();
        } else {
            this.A0H = c53872ab;
        }
        if (i <= 0) {
            i = C0CS.A00(context, 50.0f);
        }
        Preconditions.checkArgument(i > 0);
        if (this.A00 != i) {
            this.A00 = i;
            C53922ag c53922ag = (C53922ag) this.A0C;
            C53472Zx c53472Zx = c53922ag.A00;
            c53922ag.setIntrinsicWidth(c53472Zx.A00);
            c53922ag.setIntrinsicHeight(c53472Zx.A00);
            A02(this);
        }
        if (path != null) {
            Object obj = this.A0C;
            float f2 = this.A00;
            ((ShapeDrawable) obj).setShape(new PathShape(path, f2, f2));
            C53872ab c53872ab5 = this.A0H;
            c53872ab5.A01 = path;
            c53872ab5.invalidateSelf();
        } else if (f > 0.0f) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) this.A0C;
            float[] fArr = new float[8];
            C18Q.A0b(fArr, f);
            shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
        } else {
            A0C(z);
        }
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(this.A0C);
        Drawable drawable2 = this.A03;
        if (drawable2 != null) {
            arrayList.add(drawable2);
        }
        arrayList.add(this.A0H);
        arrayList.add(this.A0R);
        this.A04 = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[arrayList.size()]));
    }

    public void A0A(Context context, AttributeSet attributeSet, C53612aB c53612aB, C53872ab c53872ab, int i) {
        C53872ab c53872ab2 = c53872ab;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2a, i, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2Z, i, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, 0);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, false);
        float dimension = typedArrayObtainStyledAttributes2.getDimension(1, 0.0f);
        boolean z2 = typedArrayObtainStyledAttributes2.getBoolean(3, false);
        int color = typedArrayObtainStyledAttributes2.getColor(2, A0U);
        typedArrayObtainStyledAttributes2.recycle();
        if (c53872ab == null) {
            c53872ab2 = new C53872ab(context, attributeSet, i);
        }
        A09(context, null, drawable, c53612aB, c53872ab2, dimension, dimensionPixelSize, color, z, z2);
    }

    public void A0B(C53512a1 c53512a1) {
        this.A0F = c53512a1;
        A02(this);
    }

    public void A0C(boolean z) {
        ((ShapeDrawable) this.A0C).setShape(z ? new OvalShape() : new RectShape());
    }
}
