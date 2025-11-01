package p000X;

import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.ViewOutlineProvider;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.205 */
/* loaded from: classes2.dex */
public final class AnonymousClass205 implements C4JP, C4BZ {
    public int A00;
    public int A01;
    public int A02;
    public Rect A03;
    public Drawable A04;
    public SparseArray A05;
    public C27M A06;
    public C2G8 A07;
    public C42051so A08;
    public String A09;
    public boolean A0A;

    public static final C27M A00(AnonymousClass205 anonymousClass205) {
        C27M c27m = anonymousClass205.A06;
        if (c27m != null) {
            return c27m;
        }
        C27M c27m2 = new C27M();
        anonymousClass205.A06 = c27m2;
        return c27m2;
    }

    public static final C2G8 A01(AnonymousClass205 anonymousClass205) {
        C2G8 c2g8 = anonymousClass205.A07;
        if (c2g8 != null) {
            return c2g8;
        }
        C2G8 c2g82 = new C2G8();
        anonymousClass205.A07 = c2g82;
        return c2g82;
    }

    public static final C42051so A02(AnonymousClass205 anonymousClass205) {
        C42051so c42051so = anonymousClass205.A08;
        if (c42051so != null) {
            return c42051so;
        }
        C42051so c42051so2 = new C42051so();
        anonymousClass205.A08 = c42051so2;
        return c42051so2;
    }

    @NeverInline
    public void A03(float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= Constants.LOAD_RESULT_WITH_VDEX_ODEX;
        c27mA00.A00 = f;
    }

    @NeverInline
    public void A04(float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c27mA00.A01 = f;
    }

    @NeverInline
    public void A05(float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
        c27mA00.A02 = f;
    }

    @NeverInline
    public void A06(float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= Constants.LOAD_RESULT_PGO;
        c27mA00.A03 = f;
    }

    @NeverInline
    public void A07(float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 65536;
        c27mA00.A04 = f;
    }

    @NeverInline
    public void A08(float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 128;
        c27mA00.A05 = f;
    }

    @NeverInline
    public void A09(float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        c27mA00.A06 = f;
    }

    @NeverInline
    public void A0A(float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 32;
        c27mA00.A07 = f;
    }

    @NeverInline
    public void A0B(float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 512;
        c27mA00.A08 = f;
    }

    @NeverInline
    public void A0C(float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 8;
        c27mA00.A09 = f;
    }

    @NeverInline
    public void A0D(float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 2;
        c27mA00.A0A = f;
    }

    public final void A0E(float f) {
        C42051so c42051soA02 = A02(this);
        c42051soA02.A00 = f;
        long j = c42051soA02.A0H;
        c42051soA02.A0H = f == 1.0f ? j & (-1048577) : j | 1048576;
        int i = this.A02;
        int i2 = i | 8;
        if (f == 1.0f) {
            i2 = i & (-9);
        }
        this.A02 = i2;
    }

    public final void A0F(float f) {
        C42051so c42051soA02 = A02(this);
        c42051soA02.A01 = f;
        long j = c42051soA02.A0H;
        c42051soA02.A0H = f == 0.0f ? j & (-2097153) : j | 2097152;
        int i = this.A02;
        int i2 = i | 16;
        if (f == 0.0f) {
            i2 = i & (-17);
        }
        this.A02 = i2;
    }

    public final void A0G(float f) {
        C42051so c42051soA02 = A02(this);
        c42051soA02.A04 = f;
        long j = c42051soA02.A0H;
        c42051soA02.A0H = f == 1.0f ? j & (-524289) : j | 524288;
        int i = this.A02;
        int i2 = i | 4;
        if (f == 1.0f) {
            i2 = i & (-5);
        }
        this.A02 = i2;
    }

    public final void A0H(float f) {
        C42051so c42051soA02 = A02(this);
        c42051soA02.A0H |= OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_NEEDED;
        c42051soA02.A05 = f;
    }

    @NeverInline
    public void A0I(int i) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 131072;
        c27mA00.A0B = i;
    }

    @NeverInline
    public void A0J(int i) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 64;
        c27mA00.A0D = i;
    }

    @NeverInline
    public void A0K(int i) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 4096;
        c27mA00.A0Q = new C2GQ(i);
    }

    @NeverInline
    public void A0L(int i) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 1024;
        c27mA00.A0E = i;
    }

    @NeverInline
    public void A0M(int i) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 16;
        c27mA00.A0F = i;
    }

    @NeverInline
    public void A0N(int i) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 256;
        c27mA00.A0G = i;
    }

    @NeverInline
    public void A0O(int i) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 4;
        c27mA00.A0H = i;
    }

    @NeverInline
    public void A0P(int i) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 1;
        c27mA00.A0J = i;
    }

    public final void A0Q(Drawable drawable) {
        this.A02 |= 1;
        this.A04 = drawable;
        if (drawable != null) {
            Rect rect = new Rect();
            drawable.getPadding(rect);
            if (rect.bottom == 0 && rect.top == 0 && rect.left == 0 && rect.right == 0) {
                return;
            }
            this.A03 = rect;
        }
    }

    @NeverInline
    public final void A0R(SparseArray sparseArray) {
        C42051so c42051soA02 = A02(this);
        c42051soA02.A0H |= 4;
        SparseArray sparseArray2 = c42051soA02.A0I;
        if (sparseArray2 != null) {
            sparseArray = AbstractC65222xO.A00(sparseArray2, sparseArray);
        }
        c42051soA02.A0I = sparseArray;
    }

    public final void A0S(ViewOutlineProvider viewOutlineProvider) {
        C42051so c42051soA02 = A02(this);
        c42051soA02.A0H |= OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED;
        c42051soA02.A0J = viewOutlineProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0T(C41681s6 c41681s6, C29G c29g) {
        boolean z;
        Drawable drawable;
        boolean z2;
        Drawable drawable2;
        C27O c27o;
        C2GQ c2gq;
        int i = this.A00;
        int i2 = this.A01;
        if (i != 0 || i2 != 0) {
            c41681s6.A00 = i;
            c41681s6.A01 = i2;
            Context context = c41681s6.A0C;
            C24750yX.A0G(context, 0);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC179338bs.A00, i, i2);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 18) {
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    c29g.A06 |= 128;
                    c29g.A03 = i4;
                } else if (index == 6) {
                    c29g.A0n = typedArrayObtainStyledAttributes.getBoolean(index, false);
                } else if (index == 0) {
                    TypedValue typedValue = C3F4.A00;
                    synchronized (typedValue) {
                        typedArrayObtainStyledAttributes.getValue(0, typedValue);
                        int i5 = typedValue.type;
                        if (i5 >= 28) {
                            z2 = i5 <= 31;
                        }
                    }
                    if (z2) {
                        drawable2 = new C480229l(typedArrayObtainStyledAttributes.getColor(index, 0));
                    } else {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        drawable2 = resourceId == 0 ? null : context.getDrawable(resourceId);
                    }
                    c29g.A06 |= 262144;
                    c29g.A0B = drawable2;
                } else if (index == 14) {
                    TypedValue typedValue2 = C3F4.A00;
                    synchronized (typedValue2) {
                        typedArrayObtainStyledAttributes.getValue(14, typedValue2);
                        int i6 = typedValue2.type;
                        if (i6 >= 28) {
                            z = i6 <= 31;
                        }
                    }
                    if (z) {
                        drawable = new C480229l(typedArrayObtainStyledAttributes.getColor(index, 0));
                    } else {
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        drawable = resourceId2 == 0 ? null : context.getDrawable(resourceId2);
                    }
                    c29g.A06 |= 524288;
                    c29g.A0C = drawable;
                } else if (index == 17) {
                    C42051so c42051soA00 = C29G.A00(c29g);
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    c42051soA00.A0H |= 1;
                    c42051soA00.A0g = string;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            c41681s6.A00 = 0;
            c41681s6.A01 = 0;
        }
        C42051so c42051so = this.A08;
        if (c42051so != null) {
            if (c29g.A0r || c29g.A0M != null) {
                c42051so.A01(C29G.A00(c29g));
            } else {
                c29g.A0M = c42051so;
            }
        }
        int i7 = this.A02;
        if ((i7 & 1) != 0) {
            Drawable drawable3 = this.A04;
            c29g.A06 |= 262144;
            c29g.A0B = drawable3;
            c29g.A0A = this.A03;
        }
        C27M c27m = this.A06;
        if (c27m != null && (c2gq = c27m.A0Q) != null) {
            int i8 = c2gq.A00;
            c29g.A06 |= 1;
            c29g.A0P = new C2GQ(i8);
        }
        if ((i7 & 2) != 0) {
            c29g.A0a = this.A09;
        }
        if (this.A0A || (i7 & 28) != 0) {
            c29g.A0o = true;
        }
        C2G8 c2g8 = this.A07;
        if (c2g8 != null) {
            int i9 = c2g8.A04;
            if ((i9 & 1) != 0) {
                int i10 = c2g8.A02;
                c29g.A06 |= 128;
                c29g.A03 = i10;
            }
            if ((i9 & 2) != 0) {
                c29g.A0n = c2g8.A0N;
            }
            if ((262144 & i9) != 0) {
                boolean z3 = c2g8.A0M;
                c29g.A06 |= 8589934592L;
                c29g.A0m = z3;
            }
            if ((i9 & 4) != 0) {
                Drawable drawable4 = c2g8.A07;
                c29g.A06 |= 524288;
                c29g.A0C = drawable4;
            }
            if ((i9 & 1024) != 0) {
                c29g.A0o = true;
            }
            if ((i9 & 8) != 0) {
                C89744Gn c89744Gn = c2g8.A0F;
                c29g.A06 |= 1048576;
                c29g.A0L = C29K.A01(c29g.A0L, c89744Gn);
            }
            if ((c2g8.A04 & 16) != 0) {
                C89744Gn c89744Gn2 = c2g8.A0A;
                c29g.A06 |= 2097152;
                c29g.A0G = C29K.A01(c29g.A0G, c89744Gn2);
            }
            if ((c2g8.A04 & 32) != 0) {
                C89744Gn c89744Gn3 = c2g8.A0B;
                c29g.A06 |= 4194304;
                c29g.A0H = C29K.A01(c29g.A0H, c89744Gn3);
            }
            if ((c2g8.A04 & 64) != 0) {
                C89744Gn c89744Gn4 = c2g8.A0C;
                c29g.A06 |= 8388608;
                c29g.A0I = C29K.A01(c29g.A0I, c89744Gn4);
            }
            if ((c2g8.A04 & 128) != 0) {
                C89744Gn c89744Gn5 = c2g8.A0D;
                c29g.A06 |= 16777216;
                c29g.A0J = C29K.A01(c29g.A0J, c89744Gn5);
            }
            if ((c2g8.A04 & 65536) != 0) {
                C89744Gn c89744Gn6 = c2g8.A0E;
                c29g.A06 |= 2147483648L;
                c29g.A0K = C29K.A01(c29g.A0K, c89744Gn6);
            }
            int i11 = c2g8.A04;
            if ((i11 & 512) != 0) {
                String str = c2g8.A0H;
                String str2 = c2g8.A0I;
                if (str != null && str.length() != 0) {
                    c29g.A06 |= 134217728;
                    c29g.A0b = str;
                    c29g.A0c = str2;
                }
            }
            if ((131072 & i11) != 0) {
                EnumC51922Rv enumC51922Rv = c2g8.A0G;
                c29g.A06 |= 4294967296L;
                c29g.A0N = enumC51922Rv;
            }
            if ((i11 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                c29g.A00 = c2g8.A00;
            }
            if ((i11 & 4096) != 0) {
                c29g.A01 = c2g8.A01;
            }
            if ((i11 & 256) != 0 && (c27o = c2g8.A09) != null) {
                int i12 = C27O.A03;
                for (int i13 = 0; i13 < i12; i13++) {
                    float fA00 = c27o.A00(i13);
                    if (!AbstractC478528r.A00(fA00)) {
                        AnonymousClass277 anonymousClass277A00 = AnonymousClass277.A00(i13);
                        C24750yX.A0C(anonymousClass277A00);
                        int i14 = (int) fA00;
                        C27O c27o2 = c29g.A0F;
                        if (c27o2 == null) {
                            c27o2 = new C27O();
                            c29g.A0F = c27o2;
                        }
                        c29g.A06 |= 33554432;
                        if (c27o2 != null) {
                            c27o2.A02(anonymousClass277A00, i14);
                        }
                    }
                }
            }
            if ((c2g8.A04 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                C1287664v c1287664v = c2g8.A08;
                if (c1287664v == null) {
                    C06D.A02(c1287664v);
                    throw C0RU.createAndThrow();
                }
                c29g.A0B(c1287664v.A00, c1287664v.A01, c1287664v.A03, c1287664v.A02);
            }
            int i15 = c2g8.A04;
            if ((i15 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                StateListAnimator stateListAnimator = c2g8.A05;
                c29g.A06 |= 536870912;
                c29g.A07 = stateListAnimator;
                c29g.A0o = true;
            }
            if ((i15 & Constants.LOAD_RESULT_PGO) != 0) {
                c29g.A06 |= 1073741824;
                c29g.A05 = 0;
                c29g.A0o = true;
            }
            int i16 = c2g8.A03;
            Paint paint = c2g8.A06;
            if (i16 != -1) {
                c29g.A04 = i16;
                c29g.A08 = paint;
            }
            List list = c2g8.A0J;
            if (list != null) {
                List listA0t = c29g.A0e;
                if (listA0t == null) {
                    listA0t = AnonymousClass001.A0t();
                    c29g.A0e = listA0t;
                }
                listA0t.addAll(list);
            }
        }
    }

    @NeverInline
    public final void A0U(C89744Gn c89744Gn) {
        C42051so c42051soA02 = A02(this);
        c42051soA02.A0H |= 8;
        c42051soA02.A0K = c89744Gn;
    }

    public final void A0V(final C3CO c3co) {
        if (c3co != null) {
            this.A0A = true;
            final C3CO c3co2 = A02(this).A0b;
            if (c3co2 == null) {
                C42051so c42051soA02 = A02(this);
                c42051soA02.A0H |= 8796093022208L;
                c42051soA02.A0b = c3co;
            } else if (Build.VERSION.SDK_INT >= 31) {
                C42051so c42051soA022 = A02(this);
                C3CO c3co3 = new C3CO(c3co, c3co2) { // from class: X.33T
                    public final C3CO A00;
                    public final C3CO A01;

                    {
                        this.A01 = c3co;
                        this.A00 = c3co2;
                    }

                    @Override // p000X.C3CO
                    public RenderEffect A00() {
                        RenderEffect renderEffectCreateChainEffect = RenderEffect.createChainEffect(this.A01.A00(), this.A00.A00());
                        C24750yX.A0C(renderEffectCreateChainEffect);
                        return renderEffectCreateChainEffect;
                    }

                    public boolean equals(Object obj) {
                        if (this != obj) {
                            if (obj instanceof C33T) {
                                C33T c33t = (C33T) obj;
                                if (!C24750yX.areEqual(this.A01, c33t.A01) || !C24750yX.areEqual(this.A00, c33t.A00)) {
                                }
                            }
                            return false;
                        }
                        return true;
                    }

                    public int hashCode() {
                        return C18N.A07(this.A00, C18N.A06(this.A01));
                    }

                    public String toString() {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Chain(outer=");
                        sbA0k.append(this.A01);
                        sbA0k.append(", inner=");
                        return AnonymousClass001.A0a(this.A00, sbA0k);
                    }
                };
                c42051soA022.A0H |= 8796093022208L;
                c42051soA022.A0b = c3co3;
            }
        }
    }

    @NeverInline
    public void A0W(C28u c28u) {
        C24750yX.A0G(c28u, 0);
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
        c27mA00.A0R = c28u;
    }

    public void A0X(AnonymousClass277 anonymousClass277) {
        C24750yX.A0G(anonymousClass277, 0);
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 134217728;
        List arrayList = c27mA00.A0W;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
        }
        arrayList.add(anonymousClass277);
        c27mA00.A0W = arrayList;
    }

    @NeverInline
    public void A0Y(AnonymousClass277 anonymousClass277, float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 67108864;
        C27O c27o = c27mA00.A0K;
        if (c27o == null) {
            c27o = new C27O();
        }
        c27o.A02(anonymousClass277, f);
        c27mA00.A0K = c27o;
    }

    @NeverInline
    public void A0Z(AnonymousClass277 anonymousClass277, float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING;
        C27O c27o = c27mA00.A0M;
        if (c27o == null) {
            c27o = new C27O();
        }
        c27o.A02(anonymousClass277, f);
        c27mA00.A0M = c27o;
    }

    @NeverInline
    public void A0a(AnonymousClass277 anonymousClass277, float f) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 4194304;
        C27O c27o = c27mA00.A0O;
        if (c27o == null) {
            c27o = new C27O();
        }
        c27o.A02(anonymousClass277, f);
        c27mA00.A0O = c27o;
    }

    public void A0b(AnonymousClass277 anonymousClass277, int i) {
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 33554432;
        C27O c27o = c27mA00.A0L;
        if (c27o == null) {
            c27o = new C27O();
        }
        c27o.A02(anonymousClass277, i);
        c27mA00.A0L = c27o;
    }

    public void A0c(AnonymousClass277 anonymousClass277, int i) {
        C24750yX.A0G(anonymousClass277, 0);
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= 2097152;
        C27O c27o = c27mA00.A0P;
        if (c27o == null) {
            c27o = new C27O();
        }
        c27o.A02(anonymousClass277, i);
        c27mA00.A0P = c27o;
    }

    public final void A0d(AnonymousClass277 anonymousClass277, int i) {
        C2G8 c2g8A01 = A01(this);
        c2g8A01.A04 |= 256;
        C27O c27o = c2g8A01.A09;
        if (c27o == null) {
            c27o = new C27O();
        }
        c27o.A02(anonymousClass277, i);
        c2g8A01.A09 = c27o;
    }

    @NeverInline
    public void A0e(EnumC681138n enumC681138n, int i) {
        C27M c27mA00 = A00(this);
        c27mA00.A0S = enumC681138n;
        c27mA00.A0C = i;
    }

    @NeverInline
    public void A0f(C2GD c2gd) {
        C24750yX.A0G(c2gd, 0);
        C27M c27mA00 = A00(this);
        c27mA00.A0I |= Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
        c27mA00.A0T = c2gd;
    }

    @NeverInline
    public void A0g(boolean z) {
        A00(this).A0Y = z;
    }

    @Override // p000X.C4BZ
    /* renamed from: A0h */
    public boolean isEquivalentTo(AnonymousClass205 anonymousClass205) {
        return this == anonymousClass205 || (anonymousClass205 != null && this.A02 == anonymousClass205.A02 && this.A0A == anonymousClass205.A0A && this.A00 == anonymousClass205.A00 && this.A01 == anonymousClass205.A01 && AbstractC77023hq.A00(this.A04, anonymousClass205.A04) && C2HV.A01(this.A07, anonymousClass205.A07) && C2HV.A01(this.A08, anonymousClass205.A08) && C2HV.A01(this.A06, anonymousClass205.A06) && C24750yX.areEqual(this.A09, anonymousClass205.A09) && C2HV.A00(this.A05, anonymousClass205.A05));
    }

    @Override // p000X.C4JP
    public void CgP(AnonymousClass277 anonymousClass277, int i) {
        C24750yX.A0G(anonymousClass277, 0);
        A00(this).CgP(anonymousClass277, i);
    }
}
