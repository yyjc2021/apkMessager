package p000X;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.TextAppearanceSpan;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.rendercore.text.RCTextView;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: X.Txl */
/* loaded from: classes11.dex */
public final class CallableC59793Txl implements Callable {

    /* renamed from: $t */
    public final int f3427$t;
    public final Object A00;

    public CallableC59793Txl(Object obj, int i) {
        this.f3427$t = i;
        this.A00 = obj;
    }

    public static AccessibilityNodeInfo A00(CallableC59793Txl callableC59793Txl) {
        return ((SMV) callableC59793Txl.A00).A0D();
    }

    public static AccessibilityNodeInfo A01(CallableC59793Txl callableC59793Txl) {
        return ((SMV) callableC59793Txl.A00).A0F().A02;
    }

    public static void A02(NFD nfd, SX7 sx7, Object obj, int i) {
        nfd.A01(sx7, new CallableC59793Txl(obj, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:737:0x054f, code lost:
    
        if (r1 != 1) goto L855;
     */
    /* JADX WARN: Code restructure failed: missing block: B:739:0x0559, code lost:
    
        return r5.iterator().next();
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        Bitmap bitmapCreateBitmap;
        Rect rectCopyBounds;
        ArrayList arrayListA0t;
        Number number;
        HashSet hashSetA0x;
        int size;
        TC4 tc4A01;
        boolean z;
        String strA01;
        String strA012;
        TC4 tc4A00;
        Integer numValueOf;
        boolean z2;
        TC4 tc4A002;
        Integer numValueOf2;
        boolean z3;
        TC4 tc4A003;
        Object obj;
        Integer numValueOf3;
        boolean z4;
        switch (this.f3427$t) {
            case 1:
                return new HashSet(Collections.singletonList(Integer.valueOf(((SM8) this.A00).A00.getColor())));
            case 2:
                return Float.valueOf(((SM8) this.A00).A00.getAlpha() / 255.0f);
            case 3:
                SMD smd = (SMD) this.A00;
                smd.A0c().A0u();
                ColorFilter colorFilter = smd.A00.getColorFilter();
                if (colorFilter instanceof C45881zw) {
                    return Integer.valueOf(((C45881zw) colorFilter).A00);
                }
                return null;
            case 4:
                return ((SMD) this.A00).A00.getClass();
            case 5:
                return ((SMD) this.A00).A00.copyBounds();
            case 6:
                return Float.valueOf(((SMD) this.A00).A00.getAlpha() / 255.0f);
            case 7:
                arrayListA0t = null;
                SMB smb = (SMB) this.A00;
                GradientDrawable gradientDrawable = smb.A00;
                if (gradientDrawable.getShape() == 0) {
                    float fA05 = AbstractC36438HSt.A05(((NMM) smb).A00.getContext());
                    try {
                        float[] cornerRadii = gradientDrawable.getCornerRadii();
                        if (cornerRadii != null) {
                            arrayListA0t = AnonymousClass001.A0t();
                            for (float f : cornerRadii) {
                                arrayListA0t.add(Float.valueOf(f / fA05));
                            }
                        }
                    } catch (NullPointerException unused) {
                    }
                    return Collections.singletonList(Float.valueOf(gradientDrawable.getCornerRadius() / fA05));
                }
                return arrayListA0t;
            case 8:
                return ((SMB) this.A00).A01();
            case 9:
                return Integer.valueOf(((NMM) this.A00).A00.getId());
            case 10:
                return new HashSet(Collections.singletonList(Integer.valueOf(((SM9) this.A00).A00.getPaint().getColor())));
            case 11:
                return Float.valueOf(((SM9) this.A00).A00.getPaint().getAlpha() / 255.0f);
            case 12:
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                Iterator it = ((SMF) this.A00).A00.A05.iterator();
                while (true) {
                    arrayListA0t = null;
                    if (it.hasNext()) {
                        AbstractC58562TSq abstractC58562TSq = (AbstractC58562TSq) it.next();
                        TC4 tc4A012 = abstractC58562TSq instanceof SMH ? AbstractC58562TSq.A01(null) : abstractC58562TSq instanceof SMI ? AbstractC58562TSq.A01(Integer.valueOf(((SMI) abstractC58562TSq).A00.getBackgroundColor())) : AbstractC58562TSq.A00();
                        if (!tc4A012.A01) {
                            Object obj2 = tc4A012.A00;
                            if (obj2 != null) {
                                hashSetA0x2.add(obj2);
                            }
                        }
                    } else if (hashSetA0x2.size() == 1) {
                        HashSet hashSetA0x3 = AnonymousClass001.A0x();
                        hashSetA0x2.add(hashSetA0x2.iterator().next());
                        return hashSetA0x3;
                    }
                }
                return arrayListA0t;
            case 13:
                return Float.valueOf(((SMF) this.A00).A00.A02 == null ? 1.0f : r0.getPaint().getAlpha() / 255.0f);
            case 14:
                SMF smf = (SMF) this.A00;
                NMM nmmA0Z = smf.A0Z();
                Rect rectA01 = smf.A01();
                if (nmmA0Z == null || rectA01 == null || (bitmapCreateBitmap = (Bitmap) nmmA0Z.A0d().A00(SX7.A1I)) == null) {
                    return null;
                }
                if (!rectA01.equals(nmmA0Z.A0o())) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(rectA01.width(), rectA01.height(), Bitmap.Config.ARGB_8888);
                    new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapCreateBitmap, -rectA01.left, -rectA01.top, (Paint) null);
                    return bitmapCreateBitmap2;
                }
                return bitmapCreateBitmap;
            case 15:
                return ((SMF) this.A00).A00.A03.toString();
            case 16:
                for (AbstractC58562TSq abstractC58562TSq2 : ((SMF) this.A00).A00.A05) {
                    if (abstractC58562TSq2 instanceof SML) {
                        int i = ((SML) abstractC58562TSq2).A00.A03;
                        if (i != 0) {
                            numValueOf3 = Integer.valueOf(i);
                            z4 = false;
                        } else {
                            numValueOf3 = null;
                            z4 = true;
                        }
                        tc4A003 = new TC4(numValueOf3, z4);
                    } else {
                        tc4A003 = AbstractC58562TSq.A00();
                    }
                    if (!tc4A003.A01 && (obj = tc4A003.A00) != null) {
                        return obj;
                    }
                }
                return null;
            case 17:
                hashSetA0x = AnonymousClass001.A0x();
                SMF smf2 = (SMF) this.A00;
                Iterator it2 = smf2.A00.A05.iterator();
                while (true) {
                    arrayListA0t = null;
                    if (it2.hasNext()) {
                        AbstractC58562TSq abstractC58562TSq3 = (AbstractC58562TSq) it2.next();
                        if (abstractC58562TSq3 instanceof SMR) {
                            SMR smr = (SMR) abstractC58562TSq3;
                            float textSize = smr.A01.getTextSize();
                            if (textSize != -1.0f) {
                                numValueOf2 = Integer.valueOf(AbstractC50863Ofy.A03(textSize, smr.A00));
                                z3 = false;
                            } else {
                                numValueOf2 = null;
                                z3 = true;
                            }
                            tc4A002 = new TC4(numValueOf2, z3);
                        } else if (abstractC58562TSq3 instanceof SMP) {
                            SMP smp = (SMP) abstractC58562TSq3;
                            Layout layout = smp.A01;
                            tc4A002 = new TC4(layout == null ? null : Integer.valueOf(AbstractC50863Ofy.A03(layout.getPaint().getTextSize() * smp.A02.getSizeChange(), smp.A00)), false);
                        } else if (abstractC58562TSq3 instanceof SMH) {
                            tc4A002 = AbstractC58562TSq.A01(null);
                        } else if (abstractC58562TSq3 instanceof SMN) {
                            SMN smn = (SMN) abstractC58562TSq3;
                            AbsoluteSizeSpan absoluteSizeSpan = smn.A01;
                            float size2 = absoluteSizeSpan.getSize();
                            if (!absoluteSizeSpan.getDip()) {
                                size2 /= smn.A00;
                            }
                            tc4A002 = AbstractC58562TSq.A01(Integer.valueOf(Math.round(size2)));
                        } else {
                            tc4A002 = AbstractC58562TSq.A00();
                        }
                        if (!tc4A002.A01) {
                            Object obj3 = tc4A002.A00;
                            if (obj3 != null) {
                                hashSetA0x.add(obj3);
                            }
                        }
                    } else {
                        size = hashSetA0x.size();
                        if (size == 0) {
                            return smf2.A04(SX7.A1P);
                        }
                    }
                }
                return arrayListA0t;
            case 18:
                hashSetA0x = AnonymousClass001.A0x();
                SMF smf3 = (SMF) this.A00;
                Iterator it3 = smf3.A00.A05.iterator();
                while (true) {
                    arrayListA0t = null;
                    if (it3.hasNext()) {
                        AbstractC58562TSq abstractC58562TSq4 = (AbstractC58562TSq) it3.next();
                        if (abstractC58562TSq4 instanceof SMR) {
                            SMR smr2 = (SMR) abstractC58562TSq4;
                            ColorStateList textColor = smr2.A01.getTextColor();
                            if (textColor != null) {
                                numValueOf = Integer.valueOf(textColor.getColorForState(smr2.A02.getDrawableState(), textColor.getDefaultColor()));
                                z2 = false;
                            } else {
                                numValueOf = null;
                                z2 = true;
                            }
                            tc4A00 = new TC4(numValueOf, z2);
                        } else if (abstractC58562TSq4 instanceof SMJ) {
                            tc4A00 = AbstractC58562TSq.A01(Integer.valueOf(((SMJ) abstractC58562TSq4).A00.getForegroundColor()));
                        } else if (abstractC58562TSq4 instanceof SMH) {
                            tc4A00 = AbstractC58562TSq.A01(null);
                        } else if (abstractC58562TSq4 instanceof SMO) {
                            SMO smo = (SMO) abstractC58562TSq4;
                            Layout layout2 = smo.A01;
                            TypedArray typedArrayObtainStyledAttributes = null;
                            if (layout2 == null) {
                                tc4A00 = new TC4(null, false);
                            } else {
                                TextPaint textPaint = new TextPaint();
                                textPaint.set(layout2.getPaint());
                                smo.A02.updateDrawState(textPaint);
                                int color = textPaint.getColor();
                                if (color == 0) {
                                    try {
                                        typedArrayObtainStyledAttributes = smo.A00.obtainStyledAttributes(new int[]{R.attr.textColorLink});
                                        color = typedArrayObtainStyledAttributes.getColor(0, 0);
                                        typedArrayObtainStyledAttributes.recycle();
                                    } catch (Throwable th) {
                                        if (typedArrayObtainStyledAttributes != null) {
                                            typedArrayObtainStyledAttributes.recycle();
                                        }
                                        throw th;
                                    }
                                }
                                tc4A00 = new TC4(Integer.valueOf(color), color == 0);
                            }
                        } else {
                            tc4A00 = AbstractC58562TSq.A00();
                        }
                        if (!tc4A00.A01) {
                            Object obj4 = tc4A00.A00;
                            if (obj4 != null) {
                                hashSetA0x.add(obj4);
                            }
                        }
                    } else {
                        size = hashSetA0x.size();
                        if (size == 0) {
                            return smf3.A04(SX7.A1J);
                        }
                    }
                }
                return arrayListA0t;
            case 19:
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                SMF smf4 = (SMF) this.A00;
                Iterator it4 = smf4.A00.A05.iterator();
                while (it4.hasNext()) {
                    TC4 tc4A03 = ((AbstractC58562TSq) it4.next()).A03();
                    if (!tc4A03.A01) {
                        Object obj5 = tc4A03.A00;
                        if (obj5 == null) {
                            return 400;
                        }
                        hashSetA0x4.add(obj5);
                    }
                }
                int size3 = hashSetA0x4.size();
                return size3 == 0 ? smf4.A04(SX7.A0K) : size3 == 1 ? hashSetA0x4.iterator().next() : Collections.min(hashSetA0x4);
            case 20:
                hashSetA0x = AnonymousClass001.A0x();
                SMF smf5 = (SMF) this.A00;
                Iterator it5 = smf5.A00.A05.iterator();
                while (true) {
                    arrayListA0t = null;
                    if (it5.hasNext()) {
                        AbstractC58562TSq abstractC58562TSq5 = (AbstractC58562TSq) it5.next();
                        if (abstractC58562TSq5 instanceof SMM) {
                            String str = ((SMM) abstractC58562TSq5).A00.A00;
                            String str2 = null;
                            boolean z5 = true;
                            if (str != null) {
                                str2 = str;
                                z5 = false;
                            }
                            tc4A01 = new TC4(str2, z5);
                        } else if (abstractC58562TSq5 instanceof SMQ) {
                            SMQ smq = (SMQ) abstractC58562TSq5;
                            z = false;
                            TypefaceSpan typefaceSpan = smq.A02;
                            Typeface typeface = typefaceSpan.getTypeface();
                            if (typeface == null || smq.A03 == null) {
                                String family = typefaceSpan.getFamily();
                                if (family == null || smq.A03 == null) {
                                    tc4A01 = AbstractC58562TSq.A00();
                                } else {
                                    Map map = TRc.A00;
                                    AbstractC58562TSq.A02(map, family);
                                    C40738JQh c40738JQh = (C40738JQh) map.get(family);
                                    strA01 = c40738JQh == null ? null : c40738JQh.A01;
                                }
                            } else {
                                strA01 = TRc.A01(smq.A00, typeface);
                            }
                            tc4A01 = new TC4(strA01, z);
                        } else if (abstractC58562TSq5 instanceof SMR) {
                            SMR smr3 = (SMR) abstractC58562TSq5;
                            TEF tef = smr3.A03;
                            z = true;
                            strA01 = null;
                            if (tef == null) {
                                tc4A01 = new TC4(strA01, z);
                            } else {
                                TextAppearanceSpan textAppearanceSpan = smr3.A01;
                                String family2 = textAppearanceSpan.getFamily();
                                if (family2 != null) {
                                    Map map2 = TRc.A00;
                                    AbstractC58562TSq.A02(map2, family2);
                                    C40738JQh c40738JQh2 = (C40738JQh) map2.get(family2);
                                    strA012 = c40738JQh2 == null ? null : c40738JQh2.A01;
                                } else {
                                    Typeface typefaceA00 = tef.A00(textAppearanceSpan);
                                    if (typefaceA00 != null) {
                                        strA012 = TRc.A01(smr3.A02.getContext(), typefaceA00);
                                    }
                                    tc4A01 = new TC4(strA01, z);
                                }
                                tc4A01 = new TC4(strA012, false);
                            }
                        } else {
                            tc4A01 = abstractC58562TSq5 instanceof SMH ? AbstractC58562TSq.A01(null) : AbstractC58562TSq.A00();
                        }
                        if (!tc4A01.A01) {
                            Object obj6 = tc4A01.A00;
                            if (obj6 != null) {
                                hashSetA0x.add(obj6);
                            }
                        }
                    } else {
                        size = hashSetA0x.size();
                        if (size == 0) {
                            return smf5.A04(SX7.A0J);
                        }
                    }
                }
                return arrayListA0t;
            case 21:
                return ((SMF) this.A00).A01();
            case 22:
                NMM nmmA0Z2 = ((NMM) this.A00).A0Z();
                if (nmmA0Z2 == null) {
                    return AbstractC36435HSq.A0Y();
                }
                Rect rectA0n = nmmA0Z2.A0n();
                return new Rect(0, 0, rectA0n.width(), rectA0n.width());
            case 23:
                SMT smt = (SMT) this.A00;
                List listA0q = smt.A0q();
                TextView textView = smt.A00;
                int currentTextColor = textView.getCurrentTextColor();
                boolean zA1T = C18O.A1T((textView.getShadowRadius() > 0.0f ? 1 : (textView.getShadowRadius() == 0.0f ? 0 : -1)));
                float f2 = textView.getResources().getDisplayMetrics().density;
                if (Color.alpha(currentTextColor) == 255 && !zA1T && f2 >= 2.0f && listA0q.isEmpty()) {
                    return null;
                }
                int shadowColor = textView.getShadowColor();
                float shadowDx = textView.getShadowDx();
                float shadowDy = textView.getShadowDy();
                float shadowRadius = textView.getShadowRadius();
                textView.getPaint().clearShadowLayer();
                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(textView.getWidth(), textView.getHeight(), Bitmap.Config.ARGB_8888);
                textView.draw(new Canvas(bitmapCreateBitmap3));
                textView.getPaint().setShadowLayer(shadowRadius, shadowDx, shadowDy, shadowColor);
                return bitmapCreateBitmap3;
            case 24:
                TextView textView2 = ((SMT) this.A00).A00;
                if (textView2.getShadowRadius() != 0.0f) {
                    return Integer.valueOf(textView2.getShadowColor());
                }
                return null;
            case 25:
                SMT smt2 = (SMT) this.A00;
                return Integer.valueOf(AbstractC50863Ofy.A03(smt2.A00.getTextSize(), AbstractC36438HSt.A05(((NMM) smt2).A00.getContext())));
            case 26:
                return ((SMT) this.A00).A00.getText().toString();
            case 27:
                return Integer.valueOf(((SMT) this.A00).A00.getCurrentTextColor());
            case 28:
                int[] iArrA1Z = AbstractC36435HSq.A1Z();
                View view = ((NMM) this.A00).A00;
                view.getLocationOnScreen(iArrA1Z);
                int i2 = iArrA1Z[0];
                return new Rect(i2, iArrA1Z[1], view.getWidth() + i2, iArrA1Z[1] + view.getHeight());
            case 29:
                rectCopyBounds = null;
                if (Build.VERSION.SDK_INT >= 29 && (number = (Number) View.class.getDeclaredMethod(AbstractC165597oP.A00(547), null).invoke(((NMM) this.A00).A00, null)) != null) {
                    return Long.valueOf(number.intValue());
                }
                return rectCopyBounds;
            case 30:
                return SMV.A0N(A01(this).getHintText());
            case 31:
                return Boolean.valueOf(((SMV) this.A00).A0F().A0N());
            case 32:
                return Integer.valueOf(((NMM) this.A00).A00.getAccessibilityTraversalBefore());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return Integer.valueOf(((NMM) this.A00).A00.getAccessibilityTraversalAfter());
            case 34:
                return TIJ.A00(A00(this), true);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return TIJ.A00(A00(this), false);
            case 36:
                return SMV.A0N(A00(this).getText());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return Boolean.valueOf(A00(this).isVisibleToUser());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return Boolean.valueOf(A00(this).isScrollable());
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return Boolean.valueOf(A00(this).isLongClickable());
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return Boolean.valueOf(A00(this).isFocusable());
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return Boolean.valueOf(A01(this).isHeading());
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return SMV.A0N(A01(this).getError());
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return Boolean.valueOf(A00(this).isContentInvalid());
            case 44:
                return SMV.A0N(A01(this).getTooltipText());
            case 45:
                return SMV.A0N(A01(this).getExtras().getCharSequence("AccessibilityNodeInfo.roleDescription"));
            case 46:
                return SMV.A0N(((SMV) this.A00).A0F().A04());
            case 47:
                return Boolean.valueOf(A01(this).isScreenReaderFocusable());
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return Float.valueOf(((NMM) this.A00).A00.getTranslationZ());
            case 49:
                return Boolean.valueOf(A00(this).isEnabled());
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return Boolean.valueOf(A00(this).isClickable());
            case 51:
                return Boolean.valueOf(A00(this).isSelected());
            case 52:
                return Boolean.valueOf(A00(this).isChecked());
            case 53:
                return Boolean.valueOf(A00(this).isCheckable());
            case 54:
                return SMV.A0N(A00(this).getContentDescription());
            case 55:
                return ((SMV) this.A00).A0L();
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return ((SMV) this.A00).A0J();
            case 57:
                return SMV.A0N(A00(this).getClassName());
            case 58:
                return Integer.valueOf(A00(this).getChildCount());
            case 59:
                return SMV.A0N(A01(this).getHintText());
            case 60:
                return ((SMV) this.A00).A09();
            case 61:
                List listA06 = ((SMV) this.A00).A0F().A06();
                if (listA06 != null) {
                    return AnonymousClass001.A0v(listA06);
                }
                return null;
            case 62:
                return ((NMM) this.A00).A00.getClass();
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return Float.valueOf(((NMM) this.A00).A00.getAlpha());
            case 64:
                return ((SMV) this.A00).A0R();
            case 65:
                return ((SMV) this.A00).A0H();
            case 66:
                return Boolean.valueOf(((NMM) this.A00).A00.isImportantForAccessibility());
            case 67:
                return Integer.valueOf(((NMM) this.A00).A00.getImportantForAccessibility());
            case 68:
                return Integer.valueOf(System.identityHashCode(((NMM) this.A00).A00));
            case 69:
                return Integer.valueOf(((NMM) this.A00).A00.getId());
            case 70:
            default:
                return AnonymousClass001.A0K();
            case 71:
                SMA sma = (SMA) this.A00;
                float fA052 = AbstractC36438HSt.A05(((NMM) ((NMM) sma)).A00.getContext());
                float[] fArr = sma.A00.A0C;
                arrayListA0t = AnonymousClass001.A0t();
                boolean z6 = false;
                for (float f3 : fArr) {
                    arrayListA0t.add(Float.valueOf(f3 / fA052));
                    if (f3 != 0.0f) {
                        z6 = true;
                    }
                }
                if (z6) {
                    return arrayListA0t;
                }
                return null;
            case 72:
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                AnonymousClass001.A1J(hashSetA0x5, ((SMA) this.A00).A00.A01);
                return hashSetA0x5;
            case 73:
                return Float.valueOf(((SMA) this.A00).A00.A00 / 255.0f);
            case 74:
                C2K6 c2k6 = ((SM7) this.A00).A00;
                rectCopyBounds = c2k6.copyBounds();
                C24750yX.A0C(rectCopyBounds);
                C2HL c2hl = c2k6.A01;
                if (c2hl != null) {
                    RectF rectF = new RectF(rectCopyBounds);
                    c2hl.mapRect(rectF);
                    return new Rect(C09670Ly.A01(rectF.left), C09670Ly.A01(rectF.top), C09670Ly.A01(rectF.right), C09670Ly.A01(rectF.bottom));
                }
                return rectCopyBounds;
            case 75:
                return Float.valueOf(((SMC) this.A00).A00.A09 == null ? 1.0f : r0.getPaint().getAlpha() / 255.0f);
            case 76:
                return Float.valueOf(((SMC) this.A00).A00.A01);
            case 77:
                return Integer.valueOf(((SMC) this.A00).A00.A03);
            case 78:
                SMC smc = (SMC) this.A00;
                Layout layout3 = smc.A00.A09;
                if (layout3 != null) {
                    return Integer.valueOf(AbstractC50863Ofy.A03(layout3.getPaint().getTextSize(), AbstractC36438HSt.A05(((NMM) ((NMM) smc)).A00.getContext())));
                }
                return null;
            case 79:
                CharSequence charSequence = ((SMC) this.A00).A00.A0E;
                AnonymousClass066.A00(charSequence);
                return charSequence.toString();
            case 80:
                Layout layout4 = ((SMC) this.A00).A00.A09;
                if (layout4 != null) {
                    return Integer.valueOf(layout4.getPaint().getColor());
                }
                return null;
            case 81:
                SMU smu = (SMU) this.A00;
                List listA0q2 = smu.A0q();
                RCTextView rCTextView = smu.A00;
                int color2 = rCTextView.A0B.getPaint().getColor();
                float f4 = rCTextView.getResources().getDisplayMetrics().density;
                if (Color.alpha(color2) == 255 && f4 >= 2.0f && listA0q2.isEmpty()) {
                    return null;
                }
                Spannable spannable = (Spannable) rCTextView.A0F;
                C37167Hjl[] c37167HjlArr = (C37167Hjl[]) spannable.getSpans(0, spannable.length(), C37167Hjl.class);
                int length = c37167HjlArr.length;
                int[] iArr = new int[length];
                int[] iArr2 = new int[length];
                int[] iArr3 = new int[length];
                for (int i3 = 0; i3 < length; i3++) {
                    iArr[i3] = spannable.getSpanStart(c37167HjlArr[i3]);
                    iArr2[i3] = spannable.getSpanEnd(c37167HjlArr[i3]);
                    iArr3[i3] = spannable.getSpanFlags(c37167HjlArr[i3]);
                }
                for (C37167Hjl c37167Hjl : c37167HjlArr) {
                    spannable.removeSpan(c37167Hjl);
                }
                bitmapCreateBitmap = Bitmap.createBitmap(rCTextView.getWidth(), rCTextView.getHeight(), Bitmap.Config.ARGB_8888);
                rCTextView.draw(new Canvas(bitmapCreateBitmap));
                for (int i4 = 0; i4 < length; i4++) {
                    spannable.setSpan(c37167HjlArr[i4], iArr[i4], iArr2[i4], iArr3[i4] | 18);
                }
                return bitmapCreateBitmap;
            case 82:
                SMU smu2 = (SMU) this.A00;
                return Integer.valueOf(AbstractC50863Ofy.A03(smu2.A00.A0B.getPaint().getTextSize(), AbstractC36438HSt.A05(((NMM) ((NMM) smu2)).A00.getContext())));
            case 83:
                return ((SMU) this.A00).A00.A0F.toString();
            case 84:
                return Integer.valueOf(((SMU) this.A00).A00.A0B.getPaint().getColor());
        }
    }
}
