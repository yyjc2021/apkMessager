package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.format.DateFormat;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.drawee.view.DraweeView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.composer.guidelines.GuidelinesOverlayView;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.photos.editing.BatteryStickerView;
import com.facebook.messaging.photos.editing.ImageLayer;
import com.facebook.messaging.photos.editing.InteractiveAddYoursStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveMentionStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveMusicStickerLayer;
import com.facebook.messaging.photos.editing.InteractivePollStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveStickerLayer;
import com.facebook.messaging.photos.editing.LayerEditText;
import com.facebook.messaging.photos.editing.LocationSmartStickerLayer;
import com.facebook.messaging.photos.editing.MediaOverlayLayer;
import com.facebook.messaging.photos.editing.MontageStickerLayer;
import com.facebook.messaging.photos.editing.SmartStickerLayer;
import com.facebook.messaging.photos.editing.StickerLayer;
import com.facebook.messaging.photos.editing.emojilayer.EmojiLayer;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.messaging.photos.editing.photolayer.PhotoLayer;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.UserKey;
import com.facebook.widget.FbImageView;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.K4b */
/* loaded from: classes8.dex */
public final class C42348K4b implements CallerContextable {
    public static final String __redex_internal_original_name = "SceneLayersPresenter";
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public Context A08;
    public GestureDetector A09;
    public View A0A;
    public View A0B;
    public ViewGroup A0C;
    public FbUserSession A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C40911JXo A0Q;
    public C40781JSa A0R;
    public C41630Jkl A0S;
    public GuidelinesOverlayView A0T;
    public C38792Ia7 A0U;
    public C40241J6e A0V;
    public C40994JaO A0W;
    public J7m A0X;
    public C40854JVg A0Y;
    public InterfaceC44303KuO A0Z;
    public AbstractC42001JtZ A0a;
    public C113475Ty A0b;
    public JYP A0c;
    public ImmutableList A0d;
    public ArrayList A0e;
    public Map A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public float[] A0w;
    public int A0x;
    public int A0y;

    /* JADX WARN: Removed duplicated region for block: B:26:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float A00(int i, int i2, int i3, int i4) {
        boolean z;
        if (i >= i2 - i4) {
            z = i < i3 + i4;
        }
        boolean z2 = i >= i2 && i < i3;
        if (!z) {
            return 0.0f;
        }
        if (i4 == 0 || z2) {
            return 1.0f;
        }
        return 1.0f - (Math.min(AbstractC36435HSq.A0D(i, i2), AbstractC36435HSq.A0D(i, i3)) / i4);
    }

    public static int A01(C40823JTz c40823JTz, int i, int i2, int i3) {
        FKQ fkq = c40823JTz.A05;
        float f = ((i3 / 2) - (i2 / 2)) - (c40823JTz.A01 * i3);
        int iOrdinal = fkq.ordinal();
        float f2 = 0.0f;
        if (iOrdinal == 0) {
            f = -f;
        } else if (iOrdinal != 2) {
            f = 0.0f;
        }
        float f3 = (i2 - i) / 2;
        int iOrdinal2 = c40823JTz.A04.ordinal();
        if (iOrdinal2 == 0) {
            f2 = -f3;
        } else if (iOrdinal2 == 2) {
            f2 = f3;
        }
        return (int) (f + f2);
    }

    public static int A02(C40823JTz c40823JTz, int i, int i2, int i3) {
        float f;
        float fA01;
        float f2;
        int iOrdinal = c40823JTz.A06.ordinal();
        if (iOrdinal == 0) {
            f = c40823JTz.A02 * i3;
            fA01 = AbstractC36435HSq.A01(i2 - i);
        } else {
            if (iOrdinal == 2) {
                f2 = ((1.0f - c40823JTz.A02) * i3) - i;
                return Math.round(f2 - ((i3 - i) / 2));
            }
            fA01 = (i3 - i) / 2;
            f = c40823JTz.A02 * i3;
        }
        f2 = fA01 + f;
        return Math.round(f2 - ((i3 - i) / 2));
    }

    public static Point A03(C42348K4b c42348K4b, Layer layer, int i, int i2) {
        AbstractC42001JtZ abstractC42001JtZA06 = A06(c42348K4b, layer);
        if (abstractC42001JtZA06 == null) {
            return null;
        }
        Point pointA04 = c42348K4b.A04(abstractC42001JtZA06, i, i2);
        View view = abstractC42001JtZA06.A05;
        pointA04.offset(-view.getLeft(), -view.getTop());
        return pointA04;
    }

    private Point A04(AbstractC42001JtZ abstractC42001JtZ, int i, int i2) {
        View view = this.A0B;
        int iA0M = AbstractC36435HSq.A0M(view);
        int height = view.getHeight() / 2;
        if (abstractC42001JtZ.A03) {
            abstractC42001JtZ.A03 = false;
            Matrix matrix = abstractC42001JtZ.A04;
            matrix.reset();
            View view2 = abstractC42001JtZ.A05;
            matrix.postRotate(view2.getRotation());
            matrix.postScale(view2.getScaleX(), view2.getScaleY());
            matrix.postTranslate(view2.getTranslationX(), view2.getTranslationY());
            matrix.invert(matrix);
        }
        Matrix matrix2 = abstractC42001JtZ.A04;
        float[] fArr = this.A0w;
        fArr[0] = i - iA0M;
        fArr[1] = i2 - height;
        matrix2.mapPoints(fArr);
        return new Point(((int) fArr[0]) + iA0M, ((int) fArr[1]) + height);
    }

    public static Layer A05(C42348K4b c42348K4b, int i, int i2) {
        Layer layerA01;
        C40994JaO c40994JaO = c42348K4b.A0W;
        int size = c40994JaO.A06.size();
        while (true) {
            size--;
            if (size < 0) {
                return null;
            }
            Layer layerA012 = c40994JaO.A01(size);
            Preconditions.checkNotNull(layerA012);
            if (layerA012.A0D && (layerA01 = c42348K4b.A0W.A01(size)) != null && !(layerA01 instanceof MediaOverlayLayer) && A0F(c42348K4b, A06(c42348K4b, layerA01), i, i2)) {
                return c40994JaO.A01(size);
            }
        }
    }

    public static AbstractC42001JtZ A06(C42348K4b c42348K4b, Object obj) {
        return (AbstractC42001JtZ) c42348K4b.A0f.get(obj);
    }

    public static ImmutableList A07(C42348K4b c42348K4b, int i, int i2) {
        C40994JaO c40994JaO = c42348K4b.A0W;
        ImmutableList immutableList = c40994JaO.A01;
        if (!c42348K4b.A0s && !c42348K4b.A0c.A0A && !c42348K4b.A0V.A0G && !c42348K4b.A0S()) {
            int size = c40994JaO.A06.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                Layer layerA01 = c42348K4b.A0W.A01(size);
                if (layerA01 != null && !(layerA01 instanceof MediaOverlayLayer) && A0F(c42348K4b, A06(c42348K4b, layerA01), i, i2)) {
                    Layer layerA012 = c40994JaO.A01(size);
                    Preconditions.checkNotNull(layerA012);
                    if (layerA012.A0D) {
                        ImmutableList immutableList2 = c40994JaO.A01;
                        if (immutableList2 != null) {
                            C4GG it = immutableList2.iterator();
                            while (it.hasNext()) {
                                if (layerA012 == it.next()) {
                                }
                            }
                        }
                        ImmutableList immutableListA02 = c40994JaO.A02(layerA012);
                        c40994JaO.A07(immutableListA02);
                        return immutableListA02;
                    }
                }
            }
        }
        return immutableList;
    }

    public static Object A08(C42348K4b c42348K4b, int i) {
        return c42348K4b.A0d.get(i);
    }

    public static void A09(Point point, C42348K4b c42348K4b, Layer layer) {
        Map map = c42348K4b.A0f;
        Object obj = map.get(layer);
        Preconditions.checkNotNull(obj);
        View view = ((AbstractC42001JtZ) obj).A05;
        int i = point.x;
        int i2 = point.y;
        int pivotX = (int) view.getPivotX();
        int pivotY = (int) view.getPivotY();
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        float f = pivotX - i;
        fArrA1Y[0] = f;
        float f2 = pivotY - i2;
        fArrA1Y[1] = f2;
        AbstractC42001JtZ abstractC42001JtZ = (AbstractC42001JtZ) map.get(layer);
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        View view2 = abstractC42001JtZ.A05;
        matrixA0T.postRotate(view2.getRotation());
        matrixA0T.postScale(view2.getScaleX(), view2.getScaleY());
        matrixA0T.mapPoints(fArrA1Y);
        view.setPivotX(i);
        view.setPivotY(i2);
        layer.A0A((layer.A03 + f) - ((int) fArrA1Y[0]), (layer.A04 + f2) - ((int) fArrA1Y[1]));
    }

    public static void A0A(View view, Layer layer, int i, int i2) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (measuredHeight == 0 || measuredWidth == 0) {
            return;
        }
        layer.A09(Math.min(i / measuredWidth, i2 / measuredHeight));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:58|(1:60)(2:61|(7:63|(3:64|(1:66)(1:69)|(1:68)(1:103))|70|(1:72)|73|(1:75)|76)(4:77|(2:79|(1:81)(2:82|(1:84)(2:85|(1:87))))(2:88|(1:90))|92|(2:94|(1:107)(2:98|99))(1:105)))|101|91|92|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0B(C42348K4b c42348K4b, Layer layer) {
        C40911JXo c40911JXo;
        int iA00;
        View view;
        InterfaceC09790Ms interfaceC09790Ms;
        Map map = c42348K4b.A0f;
        AbstractC42001JtZ abstractC42001JtZ = (AbstractC42001JtZ) map.remove(layer);
        if (abstractC42001JtZ == null) {
            return;
        }
        View view2 = abstractC42001JtZ.A05;
        c42348K4b.A0C.removeView(view2);
        J7m j7m = c42348K4b.A0X;
        AbstractC36438HSt.A19(view2);
        view2.setRotation(0.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        if (view2 instanceof FbDraweeView) {
            DraweeView draweeView = (DraweeView) view2;
            int iA0J = AbstractC36435HSq.A0J(j7m.A00.getResources(), C01882._name_removed__res_0x7f190025);
            ViewGroup.LayoutParams layoutParams = draweeView.getLayoutParams();
            layoutParams.height = iA0J;
            layoutParams.width = iA0J;
            draweeView.setLayoutParams(layoutParams);
            draweeView.A05(null);
            interfaceC09790Ms = j7m.A05;
            view = draweeView;
        } else {
            if (!(view2 instanceof LayerEditText)) {
                if (view2 instanceof LinearLayout) {
                    Object tag = view2.getTag();
                    if (Objects.equal(tag, "LOCATION")) {
                        interfaceC09790Ms = j7m.A0A;
                        view = view2;
                    } else if (Objects.equal(tag, "DATE")) {
                        interfaceC09790Ms = j7m.A04;
                        view = view2;
                    } else if (Objects.equal(tag, "TIME")) {
                        interfaceC09790Ms = j7m.A0D;
                        view = view2;
                    }
                } else if (view2 instanceof BatteryStickerView) {
                    interfaceC09790Ms = j7m.A03;
                    view = view2;
                }
                map.remove(layer);
                c42348K4b.A0W.A06(layer);
                abstractC42001JtZ.A0G();
                c40911JXo = c42348K4b.A0Q;
                if (c40911JXo == null) {
                    C42041JuR c42041JuR = c40911JXo.A01;
                    if (c42041JuR.A0T == null || c40911JXo.A00 == (iA00 = C42041JuR.A00(c42041JuR))) {
                        return;
                    }
                    c40911JXo.A00 = iA00;
                    JYV jyv = c42041JuR.A0T;
                    c42041JuR.A10();
                    jyv.A00.A0T();
                    return;
                }
                return;
            }
            LayerEditText layerEditText = (LayerEditText) view2;
            int i = 0;
            while (true) {
                ArrayList arrayList = layerEditText.A02;
                if (i >= (arrayList != null ? arrayList.size() : 0)) {
                    break;
                }
                ArrayList arrayList2 = layerEditText.A02;
                Preconditions.checkNotNull(arrayList2);
                layerEditText.removeTextChangedListener((TextWatcher) arrayList2.get(i));
                i++;
            }
            ArrayList arrayList3 = layerEditText.A02;
            if (arrayList3 != null) {
                arrayList3.clear();
            }
            ArrayList arrayList4 = layerEditText.A01;
            if (arrayList4 != null) {
                arrayList4.clear();
            }
            layerEditText.setHint("");
            layerEditText.setHintTextColor(-1);
            layerEditText.setText("");
            layerEditText.setTextColor(-1);
            layerEditText.setTypeface(null, 1);
            layerEditText.setGravity(1);
            layerEditText.setBackground(null);
            interfaceC09790Ms = j7m.A0C;
            view = layerEditText;
        }
        interfaceC09790Ms.Cmm(view);
        map.remove(layer);
        c42348K4b.A0W.A06(layer);
        abstractC42001JtZ.A0G();
        c40911JXo = c42348K4b.A0Q;
        if (c40911JXo == null) {
        }
    }

    public static void A0C(C42348K4b c42348K4b, Layer layer) {
        Object obj = c42348K4b.A0f.get(layer);
        Preconditions.checkNotNull(obj);
        View view = ((AbstractC42001JtZ) obj).A05;
        A09(new Point(AbstractC36435HSq.A0M(view), view.getHeight() / 2), c42348K4b, layer);
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x030a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0D(C42348K4b c42348K4b, Layer layer, boolean z) throws Resources.NotFoundException {
        boolean z2;
        boolean z3;
        int iA04;
        int iA05;
        FrameLayout.LayoutParams layoutParams;
        float fA06;
        int iA08;
        J3D j3d;
        Layer layer2;
        int iA0G;
        int iA0H;
        int measuredWidth;
        int measuredHeight;
        int i;
        if ((c42348K4b.A0H() == 0 || c42348K4b.A0G() == 0) && (layer.A0J || layer.A0F)) {
            c42348K4b.A0e.add(layer);
            return;
        }
        AbstractC42001JtZ abstractC42001JtZA0I = c42348K4b.A0I(layer);
        if (abstractC42001JtZA0I != null) {
            abstractC42001JtZA0I.A0D();
            c42348K4b.A0f.put(layer, abstractC42001JtZA0I);
            View view = abstractC42001JtZA0I.A05;
            C40823JTz c40823JTz = c42348K4b.A0G() >= c42348K4b.A0H() ? layer.A09 : layer.A08;
            if (!layer.A0J || c40823JTz == null) {
                if (layer.A0A != null) {
                    layer.A0A(r4.A01 - ((c42348K4b.A0y - r4.A03) / 2), r4.A02 - ((c42348K4b.A0x - r4.A00) / 2));
                }
                c42348K4b.A0C.addView(view);
            } else if (layer instanceof TextLayer) {
                TextView textView = (TextView) view;
                int iA0G2 = (int) (c40823JTz.A00 * c42348K4b.A0G());
                int iA0H2 = (int) (c40823JTz.A03 * c42348K4b.A0H());
                textView.measure(0, 0);
                A0A(textView, layer, iA0H2, iA0G2);
                int measuredWidth2 = (int) (textView.getMeasuredWidth() * layer.A00);
                int measuredHeight2 = (int) (textView.getMeasuredHeight() * layer.A00);
                FrameLayout.LayoutParams layoutParams2 = ((TextLayer) layer).A0C ? new FrameLayout.LayoutParams(view.getMeasuredWidth(), view.getMeasuredHeight()) : AbstractC36437HSs.A0a();
                int iOrdinal = c40823JTz.A04.ordinal();
                if (iOrdinal != 0) {
                    i = iOrdinal == 2 ? 21 : 19;
                    layer.A0A(A01(c40823JTz, measuredWidth2, iA0H2, c42348K4b.A0H()), A02(c40823JTz, measuredHeight2, iA0G2, c42348K4b.A0G()));
                    layoutParams2.gravity = 17;
                    c42348K4b.A0C.addView(textView, layoutParams2);
                }
                textView.setGravity(i);
                layer.A0A(A01(c40823JTz, measuredWidth2, iA0H2, c42348K4b.A0H()), A02(c40823JTz, measuredHeight2, iA0G2, c42348K4b.A0G()));
                layoutParams2.gravity = 17;
                c42348K4b.A0C.addView(textView, layoutParams2);
            } else if (layer instanceof SmartStickerLayer) {
                layer2 = (SmartStickerLayer) layer;
                iA0G = (int) (c40823JTz.A00 * c42348K4b.A0G());
                iA0H = (int) (c40823JTz.A03 * c42348K4b.A0H());
                view.measure(0, 0);
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int i2 = layer2 instanceof LocationSmartStickerLayer ? ((LocationSmartStickerLayer) layer2).A00 : 0;
                if ((iA0H >= measuredWidth && iA0G >= measuredHeight) || i2 != 0) {
                    layoutParams = AbstractC36437HSs.A0a();
                    layoutParams.gravity = 17;
                    layoutParams.setMargins(i2, 0, i2, 0);
                    c42348K4b.A0C.addView(view, layoutParams);
                }
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(measuredWidth, measuredHeight);
                layoutParams3.gravity = 17;
                c42348K4b.A0C.addView(view, layoutParams3);
                A0A(view, layer2, iA0H, iA0G);
            } else {
                if (layer instanceof InteractiveStickerLayer) {
                    layer2 = layer;
                    iA0G = (int) (c40823JTz.A00 * c42348K4b.A0G());
                    iA0H = (int) (c40823JTz.A03 * c42348K4b.A0H());
                    view.measure(0, 0);
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    if (iA0H >= measuredWidth && iA0G >= measuredHeight) {
                        layoutParams = AbstractC36437HSs.A0a();
                        layoutParams.gravity = 17;
                        layoutParams.setMargins(0, 0, 0, 0);
                    }
                    FrameLayout.LayoutParams layoutParams32 = new FrameLayout.LayoutParams(measuredWidth, measuredHeight);
                    layoutParams32.gravity = 17;
                    c42348K4b.A0C.addView(view, layoutParams32);
                    A0A(view, layer2, iA0H, iA0G);
                } else {
                    boolean z4 = layer instanceof ImageLayer;
                    if (z4 && ((ImageLayer) layer).A02) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    } else {
                        if (z4 && ((ImageLayer) layer).A01) {
                            float f = c40823JTz.A03;
                            View view2 = c42348K4b.A0B;
                            iA04 = (int) (f * AbstractC36435HSq.A04(view2));
                            iA05 = (int) (c40823JTz.A00 * AbstractC36435HSq.A05(view2));
                        } else {
                            int iA0H3 = c42348K4b.A0H();
                            float f2 = c40823JTz.A03;
                            iA04 = (int) (iA0H3 * f2);
                            int iA0G3 = c42348K4b.A0G();
                            float f3 = c40823JTz.A00;
                            iA05 = (int) (iA0G3 * f3);
                            if (z4 && !((ImageLayer) layer).A03) {
                                boolean zA1U = C18O.A1U(c42348K4b.A0G(), c42348K4b.A0H());
                                C0M4 c0m4 = c42348K4b.A0M;
                                HTD htd = (HTD) c0m4.get();
                                if (zA1U) {
                                    fA06 = f2 * htd.A08();
                                    iA08 = ((HTD) c0m4.get()).A06();
                                } else {
                                    fA06 = f2 * htd.A06();
                                    iA08 = ((HTD) c0m4.get()).A08();
                                }
                                float f4 = fA06 / (f3 * iA08);
                                int i3 = (int) (iA04 / f4);
                                if (i3 <= iA05) {
                                    j3d = new J3D();
                                    j3d.A01 = iA04;
                                    j3d.A00 = i3;
                                } else {
                                    int i4 = (int) (iA05 * f4);
                                    j3d = new J3D();
                                    j3d.A01 = i4;
                                    j3d.A00 = iA05;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                iA04 = j3d.A01;
                                iA05 = j3d.A00;
                            }
                            if (layer.A02 % 180.0f != 0.0f) {
                                layoutParams = new FrameLayout.LayoutParams(iA05, iA04);
                            }
                            layer.A0A(A01(c40823JTz, iA04, iA04, c42348K4b.A0H()), A02(c40823JTz, iA05, iA05, c42348K4b.A0G()));
                            layoutParams.gravity = 17;
                        }
                        layoutParams = new FrameLayout.LayoutParams(iA04, iA05);
                        layer.A0A(A01(c40823JTz, iA04, iA04, c42348K4b.A0H()), A02(c40823JTz, iA05, iA05, c42348K4b.A0G()));
                        layoutParams.gravity = 17;
                    }
                }
                c42348K4b.A0C.addView(view, layoutParams);
            }
            if (c42348K4b.A0o && layer.A06()) {
                J3P j3p = (J3P) c42348K4b.A0L.get();
                String string = c42348K4b.A0C.getResources().getString(2132032622);
                if (view.isShown() && !TextUtils.isEmpty(string)) {
                    I04 i04A01 = j3p.A01.A01(view.getContext());
                    i04A01.A0G(C0RG.A00);
                    i04A01.A03 = 2000;
                    i04A01.A0K();
                    i04A01.A0F(string);
                    i04A01.A0C(view);
                    i04A01.A0O(new C42382K5k(j3p, 1));
                }
            }
            view.setRotation(layer.A02);
            view.setOnFocusChangeListener(new K0C(c42348K4b));
            c42348K4b.A0r = true;
            if (z) {
                return;
            }
            if (abstractC42001JtZA0I instanceof C38806IaL) {
                C38806IaL c38806IaL = (C38806IaL) abstractC42001JtZA0I;
                TextLayer textLayer = c38806IaL.A0B;
                boolean z5 = true;
                if (!textLayer.A0D || textLayer.A0J) {
                    z3 = false;
                } else {
                    z3 = true;
                    if (textLayer.A0F) {
                    }
                }
                if (!textLayer.A0J && !textLayer.A0F) {
                    z5 = false;
                }
                C38806IaL.A04(c38806IaL, z3, z5);
                return;
            }
            if (abstractC42001JtZA0I instanceof C38805IaK) {
                final C38805IaK c38805IaK = (C38805IaK) abstractC42001JtZA0I;
                c38805IaK.A0I = true;
                c38805IaK.A0K(true);
                c38805IaK.A0C.postDelayed(new Runnable() { // from class: X.KSB
                    public static final String __redex_internal_original_name = "InteractivePollStickerLayerPresenter$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C38805IaK c38805IaK2 = c38805IaK;
                        C38805IaK.A02(c38805IaK2.A0C, c38805IaK2);
                    }
                }, 50L);
                return;
            }
            if (abstractC42001JtZA0I instanceof C38786IZo) {
                C38786IZo c38786IZo = (C38786IZo) abstractC42001JtZA0I;
                if (c38786IZo.A04.A0H) {
                    c38786IZo.A02.get();
                    if (C18N.A1X(C1CO.A0A(c38786IZo.A01), 36323204142223368L)) {
                        z2 = C18N.A1X(C1CO.A08(), 36323204142551052L);
                    }
                    c38786IZo.A0Q(AbstractC22353AkE.A0q(z2), true);
                    return;
                }
                return;
            }
            if (!(abstractC42001JtZA0I instanceof C38788IZq)) {
                if (abstractC42001JtZA0I instanceof C38787IZp) {
                    C38787IZp c38787IZp = (C38787IZp) abstractC42001JtZA0I;
                    if (c38787IZp.A06.A0H) {
                        c38787IZp.A0Q(true);
                        return;
                    }
                    return;
                }
                return;
            }
            C38788IZq c38788IZq = (C38788IZq) abstractC42001JtZA0I;
            C38788IZq.A00(c38788IZq, C0RG.A00);
            LayerEditText layerEditText = c38788IZq.A04;
            AbstractC36441HSw.A0S(layerEditText, true);
            layerEditText.requestFocus();
            Object objA0q = AbstractC36438HSt.A0q(((AbstractC38804IaJ) c38788IZq).A00);
            Preconditions.checkNotNull(objA0q);
            ((InputMethodManager) objA0q).showSoftInput(layerEditText, 0);
        }
    }

    public static void A0E(C42348K4b c42348K4b, ImmutableList immutableList, ImmutableList immutableList2) {
        AbstractC42001JtZ abstractC42001JtZA06;
        if (immutableList2 != null) {
            C4GG it = immutableList2.iterator();
            while (it.hasNext()) {
                AbstractC42001JtZ abstractC42001JtZA062 = A06(c42348K4b, it.next());
                if (abstractC42001JtZA062 != null) {
                    abstractC42001JtZA062.A0F();
                }
            }
        }
        int i = 0;
        c42348K4b.A0r = false;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (immutableList != null) {
            C4GG it2 = immutableList.iterator();
            while (it2.hasNext()) {
                AbstractC42001JtZ abstractC42001JtZA063 = A06(c42348K4b, it2.next());
                if (abstractC42001JtZA063 != null) {
                    builder.add((Object) abstractC42001JtZA063);
                    c42348K4b.A0C.bringChildToFront(abstractC42001JtZA063.A05);
                }
            }
        }
        ImmutableList immutableListBuild = builder.build();
        c42348K4b.A0d = immutableListBuild;
        if (c42348K4b.A0Q != null && !immutableListBuild.isEmpty() && (c42348K4b.A0d.isEmpty() || c42348K4b.A0d.size() != 1 || !(A08(c42348K4b, 0) instanceof C38800IaF))) {
            c42348K4b.A0Q.A01(c42348K4b.A0S());
        }
        while (true) {
            C40994JaO c40994JaO = c42348K4b.A0W;
            if (i >= c40994JaO.A06.size()) {
                return;
            }
            Layer layerA01 = c40994JaO.A01(i);
            if ((layerA01 instanceof ImageLayer) && ((ImageLayer) layerA01).A01 && (abstractC42001JtZA06 = A06(c42348K4b, layerA01)) != null) {
                c42348K4b.A0C.bringChildToFront(abstractC42001JtZA06.A05);
            }
            i++;
        }
    }

    public static boolean A0F(C42348K4b c42348K4b, AbstractC42001JtZ abstractC42001JtZ, int i, int i2) {
        int i3;
        if (abstractC42001JtZ == null) {
            return false;
        }
        Point pointA04 = c42348K4b.A04(abstractC42001JtZ, i, i2);
        if (!abstractC42001JtZ.A06.A0I) {
            return false;
        }
        View view = abstractC42001JtZ.A05;
        int left = view.getLeft();
        int right = view.getRight();
        int top = view.getTop();
        int bottom = view.getBottom();
        if (right - left < 48) {
            left = ((right + left) - 48) / 2;
            right = left + 48;
        }
        if (bottom - top < 48) {
            top = ((bottom + top) - 48) / 2;
            bottom = top + 48;
        }
        int i4 = pointA04.x;
        return i4 >= left && i4 < right && (i3 = pointA04.y) >= top && i3 < bottom;
    }

    public int A0G() {
        int i = this.A0x;
        return i == 0 ? this.A0B.getHeight() : i;
    }

    public int A0H() {
        int i = this.A0y;
        return i == 0 ? this.A0B.getWidth() : i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:343:0x087f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0883, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.IaK, X.JtZ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14, types: [X.IZq, X.IaJ] */
    /* JADX WARN: Type inference failed for: r2v18, types: [X.IZo, X.IaJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [X.IZp, X.IaJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20, types: [X.IaB, X.JtZ] */
    /* JADX WARN: Type inference failed for: r3v21, types: [X.IaF, X.JtZ] */
    /* JADX WARN: Type inference failed for: r3v25, types: [X.IaI, X.JtZ] */
    /* JADX WARN: Type inference failed for: r3v28, types: [X.IaG, X.JtZ] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.Ia7, X.JtZ] */
    /* JADX WARN: Type inference failed for: r3v30, types: [X.IaH, X.JtZ] */
    /* JADX WARN: Type inference failed for: r3v32, types: [X.Ia6, X.JtZ] */
    /* JADX WARN: Type inference failed for: r3v33, types: [X.Ia8, X.JtZ] */
    /* JADX WARN: Type inference failed for: r3v35, types: [X.Ia9, X.JtZ] */
    /* JADX WARN: Type inference failed for: r3v37, types: [X.IaL, X.JtZ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v19, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v21, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC42001JtZ A0I(Layer layer) {
        C38795IaA c38795IaA;
        EnumC39884IwT enumC39884IwT;
        EJK ejk;
        C38795IaA c38795IaA2;
        C38795IaA c38795IaA3;
        C38795IaA c38795IaA4;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        C38795IaA c38795IaA5;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        LinearLayout linearLayoutInflate;
        C38795IaA c38795IaA6;
        C113475Ty c113475Ty;
        Map map = this.A0f;
        if (map.containsKey(layer)) {
            return (AbstractC42001JtZ) map.get(layer);
        }
        FbUserSession fbUserSession = this.A0D;
        try {
            if (layer instanceof TextLayer) {
                TextLayer textLayer = (TextLayer) layer;
                J7m j7m = this.A0X;
                LayerEditText layerEditText = (LayerEditText) j7m.A0C.A3k();
                if (layerEditText == null) {
                    layerEditText = (LayerEditText) j7m.A01.inflate(C01932._name_removed__res_0x7f1e01ba, j7m.A02, false);
                } else {
                    Preconditions.checkState(AbstractC36440HSv.A1V(layerEditText));
                }
                if (this.A04 > 0 && ((Layer) textLayer).A0A == null) {
                    ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(layerEditText);
                    int i = this.A04;
                    marginLayoutParamsA0i.rightMargin = i;
                    marginLayoutParamsA0i.leftMargin = i;
                }
                C4MP c4mpA0W = AbstractC36436HSr.A0W(this.A0P);
                C113465Tw c113465Tw = (C113465Tw) this.A0N.get();
                C40854JVg c40854JVg = this.A0Y;
                AbstractC272018e.A0F(c4mpA0W);
                ?? c38806IaL = new C38806IaL(layerEditText, textLayer, c113465Tw);
                c38806IaL.A03 = C271818c.A00(66287);
                c38806IaL.A04 = C271818c.A00(49725);
                c38806IaL.A06 = C271818c.A00(16434);
                c38806IaL.A05 = C271918d.A00(513);
                c38806IaL.A08 = null;
                c38806IaL.A00 = new C42131JyC(c38806IaL, 7);
                c38806IaL.A0D = null;
                c38806IaL.A02 = fbUserSession;
                c38806IaL.A09 = c40854JVg;
                c38806IaL.A0B = textLayer;
                c38806IaL.A07 = layerEditText;
                layerEditText.setImeOptions(33554438);
                layerEditText.setHyphenationFrequency(2);
                if (textLayer.A0J) {
                    layerEditText.setVisibility(4);
                }
                if (textLayer.A0E) {
                    HTL htl = (HTL) c38806IaL.A05.get();
                    C40661JNd c40661JNd = new C40661JNd(c38806IaL);
                    C40662JNe c40662JNe = new C40662JNe(c38806IaL);
                    AbstractC272018e.A0F(htl);
                    C40224J5n c40224J5n = new C40224J5n();
                    c40224J5n.A05 = false;
                    c40224J5n.A02 = new JNY(c40224J5n);
                    c40224J5n.A00 = new C42131JyC(c40224J5n, 6);
                    c40224J5n.A03 = c40661JNd;
                    c40224J5n.A04 = c40662JNe;
                    c40224J5n.A01 = c40661JNd.A00.A07;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c38806IaL.A08 = c40224J5n;
                    LayerEditText layerEditText2 = c40224J5n.A01;
                    JNY jny = c40224J5n.A02;
                    ArrayList arrayListA0t = layerEditText2.A01;
                    if (arrayListA0t == null) {
                        arrayListA0t = AnonymousClass001.A0t();
                        layerEditText2.A01 = arrayListA0t;
                    }
                    arrayListA0t.add(jny);
                    layerEditText2.addTextChangedListener(c40224J5n.A00);
                }
                boolean z = textLayer.A0D;
                if (z) {
                    c113475Ty = new C113475Ty(c113465Tw);
                    c113475Ty.A09(C38806IaL.A0F);
                    c113475Ty.A0A(new C39037If9(c38806IaL));
                } else {
                    c113475Ty = null;
                }
                c38806IaL.A0C = c113475Ty;
                if (z) {
                    FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(layerEditText.getContext());
                    c38806IaL.A01 = frameLayoutA08;
                    AbstractC22356AkH.A15(frameLayoutA08, -1);
                    AbstractC36440HSv.A0x(frameLayoutA08, frameLayoutA08.getContext().getColor(C01872._name_removed__res_0x7f180052));
                } else {
                    c38806IaL.A01 = null;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c38806IaL.A0A = new C40660JNc(this);
                c38795IaA = c38806IaL;
            } else {
                if (layer instanceof StickerLayer) {
                    StickerLayer stickerLayer = (StickerLayer) layer;
                    ImageView imageViewA00 = this.A0X.A00();
                    C4MP c4mpA0t = AbstractC36435HSq.A0t(this.A0O);
                    CallerContext callerContextA08 = CallerContext.A08(C42348K4b.class, "effects_bottom_tray_in_messenger_day");
                    AbstractC272018e.A0F(c4mpA0t);
                    ?? c38794Ia9 = new C38794Ia9(imageViewA00, stickerLayer, (C113465Tw) AbstractC272018e.A05(49282));
                    c38794Ia9.A01 = fbUserSession;
                    C1CI c1ci = (C1CI) C272118f.A01(16424);
                    C2DT c2dt = (C2DT) C272118f.A01(32785);
                    C36508HWj c36508HWj = (C36508HWj) C272118f.A01(114798);
                    ExecutorService executorService = (ExecutorService) C272118f.A01(16437);
                    c38794Ia9.A07 = stickerLayer;
                    c38794Ia9.A00 = imageViewA00;
                    c38794Ia9.A02 = callerContextA08;
                    c38794Ia9.A03 = c1ci;
                    c38794Ia9.A05 = c36508HWj;
                    c38794Ia9.A04 = c2dt;
                    c38794Ia9.A08 = executorService;
                    c38795IaA6 = c38794Ia9;
                } else if (layer instanceof ImageLayer) {
                    ImageLayer imageLayer = (ImageLayer) layer;
                    ImageView imageViewA002 = this.A0X.A00();
                    C4MP c4mpA0t2 = AbstractC36435HSq.A0t(this.A0E);
                    CallerContext callerContextA082 = CallerContext.A08(C42348K4b.class, "effects_bottom_tray_in_messenger_day");
                    AbstractC272018e.A0F(c4mpA0t2);
                    ?? c38793Ia8 = new C38793Ia8(imageViewA002, imageLayer, (C113465Tw) AbstractC272018e.A05(49282));
                    c38793Ia8.A05 = (HT1) C272118f.A01(65574);
                    c38793Ia8.A02 = fbUserSession;
                    c38793Ia8.A04 = imageLayer;
                    c38793Ia8.A01 = imageViewA002;
                    c38793Ia8.A03 = callerContextA082;
                    AbstractC36436HSr.A13(imageViewA002.getResources(), imageViewA002, 2132026990);
                    c38795IaA6 = c38793Ia8;
                } else if (layer instanceof SmartStickerLayer) {
                    SmartStickerLayer smartStickerLayer = (SmartStickerLayer) layer;
                    ArtItem artItem = smartStickerLayer.A06;
                    Preconditions.checkNotNull(artItem);
                    EnumC39878IwN enumC39878IwN = artItem.A03;
                    c38795IaA = null;
                    c38795IaA = null;
                    if (enumC39878IwN != null) {
                        int iOrdinal = enumC39878IwN.ordinal();
                        if (iOrdinal == 0) {
                            J7m j7m2 = this.A0X;
                            LinearLayout linearLayout5 = (LinearLayout) j7m2.A0A.A3k();
                            if (linearLayout5 == null) {
                                linearLayout = (LinearLayout) j7m2.A01.inflate(C01932._name_removed__res_0x7f1e03a5, j7m2.A02, false);
                            } else {
                                Preconditions.checkState(AbstractC36440HSv.A1V(linearLayout5));
                                linearLayout = linearLayout5;
                            }
                            linearLayout.setTag("LOCATION");
                            C113465Tw c113465Tw2 = (C113465Tw) this.A0N.get();
                            LocationSmartStickerLayer locationSmartStickerLayer = (LocationSmartStickerLayer) smartStickerLayer;
                            int iA0H = A0H();
                            ?? c38803IaI = new C38803IaI(linearLayout, locationSmartStickerLayer, c113465Tw2);
                            c38803IaI.A09 = locationSmartStickerLayer;
                            c38803IaI.A08 = linearLayout;
                            c38803IaI.A03 = iA0H;
                            c38803IaI.A07 = AbstractC36435HSq.A0k(linearLayout, R.id._name_removed__res_0x7f0b0ce6);
                            c38803IaI.A0A = AbstractC36435HSq.A0z(c38803IaI.A08, R.id._name_removed__res_0x7f0b0ce7);
                            c38803IaI.A06 = c38803IaI.A08.getBackground();
                            Context context = linearLayout.getContext();
                            c38803IaI.A04 = context.getColor(C01872._name_removed__res_0x7f180399);
                            c38803IaI.A02 = context.getColor(C01872._name_removed__res_0x7f18028a);
                            c38803IaI.A05 = context.getColor(C01872._name_removed__res_0x7f18028b);
                            c38803IaI.A0B = ((SmartStickerLayer) c38803IaI.A09).A00.A04();
                            c38803IaI.A01 = context.getResources().getDimension(C01882._name_removed__res_0x7f1900ab);
                            c38803IaI.A00 = context.getResources().getDimension(C01882._name_removed__res_0x7f1900aa);
                            c38795IaA5 = c38803IaI;
                            linearLayout2 = linearLayout;
                        } else if (iOrdinal == 2) {
                            J7m j7m3 = this.A0X;
                            LinearLayout linearLayout6 = (LinearLayout) j7m3.A04.A3k();
                            if (linearLayout6 == null) {
                                linearLayout3 = (LinearLayout) j7m3.A01.inflate(C01932._name_removed__res_0x7f1e0177, j7m3.A02, false);
                            } else {
                                Preconditions.checkState(AbstractC36440HSv.A1V(linearLayout6));
                                linearLayout3 = linearLayout6;
                            }
                            linearLayout3.setTag("DATE");
                            ?? c38801IaG = new C38801IaG(linearLayout3, smartStickerLayer, (C113465Tw) this.A0N.get());
                            c38801IaG.A06 = fbUserSession;
                            c38801IaG.A07 = smartStickerLayer;
                            c38801IaG.A05 = linearLayout3;
                            c38801IaG.A08 = (FbTextView) linearLayout3.requireViewById(R.id._name_removed__res_0x7f0b064a);
                            c38801IaG.A09 = (FbTextView) linearLayout3.requireViewById(R.id._name_removed__res_0x7f0b064b);
                            Drawable background = linearLayout3.getBackground();
                            Preconditions.checkNotNull(background);
                            c38801IaG.A04 = background;
                            Context context2 = linearLayout3.getContext();
                            c38801IaG.A03 = context2.getColor(C01872._name_removed__res_0x7f180399);
                            c38801IaG.A02 = context2.getColor(C01872._name_removed__res_0x7f18039a);
                            c38801IaG.A00 = C0CS.A06(context2.getResources(), C01882._name_removed__res_0x7f1900a7);
                            c38801IaG.A01 = C0CS.A06(context2.getResources(), C01882._name_removed__res_0x7f1900a9);
                            Locale localeA04 = smartStickerLayer.A00.A04();
                            c38801IaG.A0C = localeA04;
                            c38801IaG.A0B = new SimpleDateFormat("EEE", localeA04);
                            c38801IaG.A0A = new SimpleDateFormat("d", localeA04);
                            c38795IaA5 = c38801IaG;
                            linearLayout2 = linearLayout3;
                        } else if (iOrdinal == 1) {
                            J7m j7m4 = this.A0X;
                            LinearLayout linearLayout7 = (LinearLayout) j7m4.A0D.A3k();
                            if (linearLayout7 == null) {
                                linearLayout4 = (LinearLayout) j7m4.A01.inflate(C01932._name_removed__res_0x7f1e07b1, j7m4.A02, false);
                            } else {
                                Preconditions.checkState(AbstractC36440HSv.A1V(linearLayout7));
                                linearLayout4 = linearLayout7;
                            }
                            linearLayout4.setTag("TIME");
                            C113465Tw c113465Tw3 = (C113465Tw) this.A0N.get();
                            Context context3 = this.A08;
                            ?? c38802IaH = new C38802IaH(linearLayout4, smartStickerLayer, c113465Tw3);
                            c38802IaH.A04 = smartStickerLayer;
                            c38802IaH.A03 = linearLayout4;
                            FbTextView fbTextView = (FbTextView) linearLayout4.requireViewById(R.id._name_removed__res_0x7f0b16fd);
                            c38802IaH.A06 = fbTextView;
                            FbTextView fbTextViewA0z = AbstractC36435HSq.A0z(linearLayout4, R.id._name_removed__res_0x7f0b16fb);
                            c38802IaH.A05 = fbTextViewA0z;
                            c38802IaH.A02 = linearLayout4.getBackground();
                            Context context4 = linearLayout4.getContext();
                            c38802IaH.A00 = context4.getColor(C01872._name_removed__res_0x7f180399);
                            c38802IaH.A01 = context4.getColor(C01872._name_removed__res_0x7f18039a);
                            boolean zIs24HourFormat = DateFormat.is24HourFormat(context3);
                            String str = zIs24HourFormat ? "HH:mm" : "h:mm";
                            int iA06 = zIs24HourFormat ? 0 : AbstractC36440HSv.A06(context3);
                            Locale localeA042 = smartStickerLayer.A00.A04();
                            c38802IaH.A09 = localeA042;
                            c38802IaH.A08 = new SimpleDateFormat(str, localeA042);
                            c38802IaH.A07 = new SimpleDateFormat("a", localeA042);
                            fbTextView.setPadding(0, 0, iA06, 0);
                            c38795IaA5 = c38802IaH;
                            linearLayout2 = linearLayout4;
                            if (fbTextViewA0z != null) {
                                fbTextViewA0z.setVisibility(zIs24HourFormat ? 8 : 0);
                                c38795IaA5 = c38802IaH;
                                linearLayout2 = linearLayout4;
                            }
                        } else if (iOrdinal == 3) {
                            J7m j7m5 = this.A0X;
                            ?? r8 = (View) j7m5.A03.A3k();
                            if (r8 == 0) {
                                linearLayoutInflate = j7m5.A01.inflate(C01932._name_removed__res_0x7f1e00a4, j7m5.A02, false);
                            } else {
                                Preconditions.checkState(AbstractC36440HSv.A1V(r8));
                                linearLayoutInflate = r8;
                            }
                            ?? c38791Ia6 = new C38791Ia6(linearLayoutInflate, smartStickerLayer, (C113465Tw) this.A0N.get());
                            c38791Ia6.A00 = fbUserSession;
                            c38795IaA5 = c38791Ia6;
                            linearLayout2 = linearLayoutInflate;
                        }
                        AbstractC36435HSq.A1S(linearLayout2);
                        c38795IaA4 = c38795IaA5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c38795IaA = c38795IaA4;
                    }
                } else if (layer instanceof MontageStickerLayer) {
                    MontageStickerLayer montageStickerLayer = (MontageStickerLayer) layer;
                    ImageView imageViewA003 = this.A0X.A00();
                    C4MP c4mpA0t3 = AbstractC36435HSq.A0t(this.A0K);
                    CallerContext callerContextA083 = CallerContext.A08(C42348K4b.class, "effects_bottom_tray_in_messenger_day");
                    AbstractC272018e.A0F(c4mpA0t3);
                    ?? c38800IaF = new C38800IaF(imageViewA003, montageStickerLayer, (C113465Tw) AbstractC272018e.A05(49282));
                    c38800IaF.A01 = fbUserSession;
                    c38800IaF.A03 = montageStickerLayer;
                    c38800IaF.A00 = imageViewA003;
                    c38800IaF.A02 = callerContextA083;
                    c38795IaA6 = c38800IaF;
                } else {
                    if (layer instanceof EmojiLayer) {
                        EmojiLayer emojiLayer = (EmojiLayer) layer;
                        Context context5 = this.A08;
                        ImageView imageView = (ImageView) ECF.A0C(LayoutInflater.from(context5), this.A0C, C01932._name_removed__res_0x7f1e01c4);
                        C18Q.A0W(emojiLayer, imageView, context5);
                        ?? c38796IaB = new C38796IaB(imageView, emojiLayer, (C113465Tw) AbstractC272018e.A05(49282));
                        c38796IaB.A05 = emojiLayer;
                        c38796IaB.A01 = imageView;
                        c38796IaB.A00 = context5;
                        c38796IaB.A06 = (InterfaceC77103i2) C272118f.A01(66287);
                        c38796IaB.A03 = (C4KU) AbstractC36436HSr.A0p();
                        c38796IaB.A04 = C273518x.A00(68468);
                        c38795IaA4 = c38796IaB;
                    } else if (layer instanceof InteractiveStickerLayer) {
                        InteractiveStickerLayer interactiveStickerLayer = (InteractiveStickerLayer) layer;
                        ArtItem artItem2 = interactiveStickerLayer.A06;
                        c38795IaA = null;
                        c38795IaA = null;
                        c38795IaA = null;
                        if (artItem2 != null && (enumC39884IwT = artItem2.A01) != null) {
                            int iOrdinal2 = enumC39884IwT.ordinal();
                            if (iOrdinal2 != 3) {
                                if (iOrdinal2 == 0) {
                                    J7m j7m6 = this.A0X;
                                    LinearLayout linearLayout8 = (LinearLayout) j7m6.A08.A3k();
                                    if (linearLayout8 == null) {
                                        linearLayout8 = (LinearLayout) j7m6.A01.inflate(C01932._name_removed__res_0x7f1e0368, j7m6.A02, false);
                                    } else {
                                        Preconditions.checkState(AbstractC36440HSv.A1V(linearLayout8));
                                    }
                                    linearLayout8.setTag("POLL");
                                    C4MP c4mpA0W2 = AbstractC36436HSr.A0W(this.A0I);
                                    C113465Tw c113465Tw4 = (C113465Tw) this.A0N.get();
                                    InteractivePollStickerLayer interactivePollStickerLayer = (InteractivePollStickerLayer) interactiveStickerLayer;
                                    C40854JVg c40854JVg2 = this.A0Y;
                                    JNZ jnz = new JNZ(this);
                                    AbstractC272018e.A0F(c4mpA0W2);
                                    ?? c38805IaK = new C38805IaK(linearLayout8, interactivePollStickerLayer, c113465Tw4);
                                    c38805IaK.A0F = (C51X) C272118f.A01(68224);
                                    c38805IaK.A0I = true;
                                    C42580KDa c42580KDa = new C42580KDa(c38805IaK);
                                    c38805IaK.A09 = c42580KDa;
                                    HV2 hv2 = new HV2(c38805IaK, 3);
                                    c38805IaK.A00 = hv2;
                                    C42274K1f c42274K1f = new C42274K1f(c38805IaK, 3);
                                    c38805IaK.A05 = c42274K1f;
                                    c38805IaK.A06 = fbUserSession;
                                    c38805IaK.A07 = (C1079354x) AbstractC272018e.A05(100813);
                                    c38805IaK.A04 = linearLayout8;
                                    c38805IaK.A08 = interactivePollStickerLayer;
                                    c38805IaK.A0E = c40854JVg2;
                                    LayerEditText layerEditText3 = (LayerEditText) linearLayout8.requireViewById(R.id._name_removed__res_0x7f0b0eb2);
                                    c38805IaK.A0C = layerEditText3;
                                    LayerEditText layerEditText4 = (LayerEditText) linearLayout8.requireViewById(R.id._name_removed__res_0x7f0b0eb0);
                                    c38805IaK.A0A = layerEditText4;
                                    LayerEditText layerEditText5 = (LayerEditText) linearLayout8.requireViewById(R.id._name_removed__res_0x7f0b0eb1);
                                    c38805IaK.A0B = layerEditText5;
                                    View viewRequireViewById = linearLayout8.requireViewById(R.id._name_removed__res_0x7f0b1584);
                                    c38805IaK.A02 = viewRequireViewById;
                                    c38805IaK.A01 = linearLayout8.requireViewById(R.id._name_removed__res_0x7f0b100c);
                                    layerEditText3.A00 = c42580KDa;
                                    layerEditText4.A00 = c42580KDa;
                                    layerEditText5.A00 = c42580KDa;
                                    layerEditText3.setOnFocusChangeListener(hv2);
                                    layerEditText4.setOnFocusChangeListener(hv2);
                                    layerEditText5.setOnFocusChangeListener(hv2);
                                    layerEditText3.setOnEditorActionListener(c42274K1f);
                                    layerEditText4.setOnEditorActionListener(c42274K1f);
                                    layerEditText5.setOnEditorActionListener(c42274K1f);
                                    InputFilter[] filters = layerEditText4.getFilters();
                                    int length = filters.length;
                                    InputFilter[] inputFilterArr = new InputFilter[length + 1];
                                    System.arraycopy(filters, 0, inputFilterArr, 0, length);
                                    inputFilterArr[length] = new InputFilter.AllCaps();
                                    layerEditText4.setFilters(inputFilterArr);
                                    InputFilter[] filters2 = layerEditText5.getFilters();
                                    int length2 = filters2.length;
                                    InputFilter[] inputFilterArr2 = new InputFilter[length2 + 1];
                                    System.arraycopy(filters2, 0, inputFilterArr2, 0, length2);
                                    inputFilterArr2[length2] = new InputFilter.AllCaps();
                                    layerEditText5.setFilters(inputFilterArr2);
                                    viewRequireViewById.setOnTouchListener(new K0X(c38805IaK));
                                    c38805IaK.A0D = jnz;
                                    FrameLayout frameLayoutA082 = AbstractC22352AkD.A08(linearLayout8.getContext());
                                    c38805IaK.A03 = frameLayoutA082;
                                    AbstractC22356AkH.A15(frameLayoutA082, -1);
                                    AbstractC36440HSv.A0x(frameLayoutA082, frameLayoutA082.getContext().getColor(C01872._name_removed__res_0x7f180052));
                                    C113475Ty c113475Ty2 = new C113475Ty(c113465Tw4);
                                    c113475Ty2.A09(C38805IaK.A0J);
                                    c113475Ty2.A0A(new C39035If7(c38805IaK));
                                    c38805IaK.A0G = c113475Ty2;
                                    c38795IaA3 = c38805IaK;
                                } else if (iOrdinal2 == 1) {
                                    J7m j7m7 = this.A0X;
                                    View viewInflate = (View) j7m7.A06.A3k();
                                    if (viewInflate == null) {
                                        viewInflate = j7m7.A01.inflate(C01932._name_removed__res_0x7f1e0366, j7m7.A02, false);
                                        AbstractC36436HSr.A0Q(viewInflate, R.id._name_removed__res_0x7f0b0eac).setImageResource(j7m7.A0F.A03(EnumC34141dR.A0K, C2JK.SIZE_32));
                                    } else {
                                        Preconditions.checkState(AbstractC36440HSv.A1V(viewInflate));
                                    }
                                    viewInflate.setTag("MENTION");
                                    C4MP c4mpA0W3 = AbstractC36436HSr.A0W(this.A0G);
                                    C113465Tw c113465Tw5 = (C113465Tw) this.A0N.get();
                                    C40854JVg c40854JVg3 = this.A0Y;
                                    KDY kdy = new KDY(this);
                                    M2q m2q = new M2q(this, 3);
                                    AbstractC272018e.A0F(c4mpA0W3);
                                    ?? c38788IZq = new C38788IZq(viewInflate, interactiveStickerLayer, kdy, c113465Tw5);
                                    c38788IZq.A08 = C0RG.A01;
                                    c38788IZq.A09 = C0RG.A00;
                                    c38788IZq.A01 = fbUserSession;
                                    c38788IZq.A02 = (InteractiveMentionStickerLayer) interactiveStickerLayer;
                                    c38788IZq.A05 = c40854JVg3;
                                    LayerEditText layerEditText6 = (LayerEditText) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0ead);
                                    c38788IZq.A04 = layerEditText6;
                                    c38788IZq.A00 = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0dd5);
                                    c38788IZq.A07 = (FbImageView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0eac);
                                    c38788IZq.A03 = kdy;
                                    layerEditText6.addTextChangedListener(m2q);
                                    c38795IaA3 = c38788IZq;
                                } else if (iOrdinal2 == 2) {
                                    InteractiveMusicStickerLayer interactiveMusicStickerLayer = (InteractiveMusicStickerLayer) interactiveStickerLayer;
                                    J7m j7m8 = this.A0X;
                                    View viewInflate2 = (View) j7m8.A07.A3k();
                                    if (viewInflate2 == null) {
                                        viewInflate2 = j7m8.A01.inflate(C01932._name_removed__res_0x7f1e0367, j7m8.A02, false);
                                    } else {
                                        Preconditions.checkState(AbstractC36440HSv.A1V(viewInflate2));
                                    }
                                    viewInflate2.setTag("MUSIC");
                                    C4MP c4mpA0W4 = AbstractC36436HSr.A0W(this.A0H);
                                    C113465Tw c113465Tw6 = (C113465Tw) this.A0N.get();
                                    C40854JVg c40854JVg4 = this.A0Y;
                                    KDZ kdz = new KDZ(fbUserSession, this);
                                    AbstractC272018e.A0F(c4mpA0W4);
                                    ?? c38786IZo = new C38786IZo(viewInflate2, interactiveMusicStickerLayer, kdz, c113465Tw6);
                                    c38786IZo.A02 = C271818c.A00(83181);
                                    c38786IZo.A01 = fbUserSession;
                                    c38786IZo.A04 = interactiveMusicStickerLayer;
                                    c38786IZo.A05 = c40854JVg4;
                                    c38786IZo.A00 = (LinearLayout) viewInflate2.requireViewById(R.id._name_removed__res_0x7f0b1584);
                                    LithoView lithoView = (LithoView) viewInflate2.requireViewById(R.id._name_removed__res_0x7f0b0ca1);
                                    c38786IZo.A03 = lithoView;
                                    lithoView.A03 = new C42489K9n(c38786IZo, 1);
                                    c38786IZo.A0N();
                                    c38795IaA3 = c38786IZo;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                AbstractC272018e.A0D();
                                c38795IaA2 = c38795IaA3;
                            } else {
                                J7m j7m9 = this.A0X;
                                View viewInflate3 = (View) j7m9.A08.A3k();
                                if (viewInflate3 == null) {
                                    viewInflate3 = j7m9.A01.inflate(C01932._name_removed__res_0x7f1e0365, j7m9.A02, false);
                                } else {
                                    Preconditions.checkState(AbstractC36440HSv.A1V(viewInflate3));
                                }
                                viewInflate3.setTag("ADD_YOURS");
                                C4MP c4mpA0W5 = AbstractC36436HSr.A0W(this.A0F);
                                C113465Tw c113465Tw7 = (C113465Tw) this.A0N.get();
                                InteractiveAddYoursStickerLayer interactiveAddYoursStickerLayer = (InteractiveAddYoursStickerLayer) interactiveStickerLayer;
                                C40854JVg c40854JVg5 = this.A0Y;
                                KDX kdx = new KDX(this);
                                AbstractC272018e.A0F(c4mpA0W5);
                                ?? c38787IZp = new C38787IZp(viewInflate3, interactiveAddYoursStickerLayer, kdx, c113465Tw7);
                                c38787IZp.A09 = new IFB();
                                c38787IZp.A01 = fbUserSession;
                                c38787IZp.A06 = interactiveAddYoursStickerLayer;
                                c38787IZp.A07 = kdx;
                                c38787IZp.A08 = c40854JVg5;
                                c38787IZp.A03 = (C57162hE) AbstractC272018e.A05(163927);
                                c38787IZp.A00 = (LinearLayout) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b1584);
                                LithoView lithoViewA0R = AbstractC22352AkD.A0R(viewInflate3, R.id._name_removed__res_0x7f0b0ca1);
                                c38787IZp.A04 = lithoViewA0R;
                                C272118f.A01(16759);
                                MontageAddYoursSticker montageAddYoursSticker = interactiveAddYoursStickerLayer.A00;
                                if ((montageAddYoursSticker != null) && montageAddYoursSticker != null && (ejk = montageAddYoursSticker.A00) != null && lithoViewA0R != null) {
                                    c38787IZp.A05 = montageAddYoursSticker;
                                    c38787IZp.A09 = JES.A00(ejk, null, null, true);
                                    lithoViewA0R.A03 = new C42489K9n(c38787IZp, 0);
                                }
                                List list = c38787IZp.A09.A06;
                                ImmutableList immutableList = C2A7.A06;
                                list.add(0, (UserKey) ECF.A1B());
                                IFB ifb = c38787IZp.A09;
                                C24750yX.A0G(ifb, 1);
                                c38787IZp.A09 = new IFB(ifb.A01, ifb.A02, ifb.A05, ifb.A04, ifb.A03, ifb.A06, ifb.A00, ifb.A09, true, ifb.A08);
                                c38787IZp.A02 = AbstractC22352AkD.A0L(viewInflate3.getContext());
                                C38787IZp.A00(c38787IZp);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c38795IaA2 = c38787IZp;
                            }
                            c38795IaA = c38795IaA2;
                        }
                    } else if (layer instanceof MediaOverlayLayer) {
                        MediaOverlayLayer mediaOverlayLayer = (MediaOverlayLayer) layer;
                        J7m j7m10 = this.A0X;
                        View viewInflate4 = (View) j7m10.A0B.A3k();
                        if (viewInflate4 == null) {
                            viewInflate4 = j7m10.A01.inflate(C01932._name_removed__res_0x7f1e03d6, j7m10.A02, false);
                        } else {
                            Preconditions.checkState(AbstractC36440HSv.A1V(viewInflate4));
                        }
                        C4MP c4mpA0t4 = AbstractC36435HSq.A0t(this.A0J);
                        C40854JVg c40854JVg6 = this.A0Y;
                        AbstractC272018e.A0F(c4mpA0t4);
                        ?? c38792Ia7 = new C38792Ia7(viewInflate4, mediaOverlayLayer, null);
                        c38792Ia7.A00 = fbUserSession;
                        c38792Ia7.A01 = mediaOverlayLayer;
                        c38792Ia7.A02 = c40854JVg6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        this.A0U = c38792Ia7;
                        c38795IaA = c38792Ia7;
                    } else if (layer instanceof PhotoLayer) {
                        PhotoLayer photoLayer = (PhotoLayer) layer;
                        C40659JNb c40659JNb = new C40659JNb(this);
                        LithoView lithoView2 = new LithoView(this.A0X.A00);
                        lithoView2.setRotation(((Layer) photoLayer).A02);
                        lithoView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, photoLayer.A05));
                        C24750yX.A0G(fbUserSession, 1);
                        C38795IaA c38795IaA7 = new C38795IaA(lithoView2, photoLayer, null);
                        c38795IaA7.A00 = fbUserSession;
                        c38795IaA7.A04 = photoLayer;
                        c38795IaA7.A02 = lithoView2;
                        c38795IaA7.A03 = c40659JNb;
                        c38795IaA7.A01 = C273318u.A01(AbstractC93734aB.A0B(lithoView2), 66205);
                        c38795IaA4 = c38795IaA7;
                    } else {
                        c38795IaA = null;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c38795IaA = c38795IaA4;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38795IaA = c38795IaA6;
            }
            if (!(c38795IaA instanceof C38794Ia9)) {
                return c38795IaA;
            }
            ((C38794Ia9) c38795IaA).A06 = new C40658JNa(this);
            return c38795IaA;
        } finally {
        }
    }

    public void A0J() {
        if (this.A0d.size() == 1 && (this.A0d.get(0) instanceof C38786IZo)) {
            A0B(this, ((AbstractC42001JtZ) A08(this, 0)).A06);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0K() {
        if (A0R()) {
            ((C38805IaK) this.A0d.get(0)).A0K(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0L() {
        if (A0S()) {
            C38806IaL.A04((C38806IaL) this.A0d.get(0), false, false);
        }
    }

    public void A0M(int i, int i2) throws Resources.NotFoundException {
        this.A0y = i;
        this.A0x = i2;
        if (A0H() <= 0 || A0G() <= 0) {
            return;
        }
        ArrayList arrayList = this.A0e;
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            A0D(this, AbstractC36435HSq.A0w(it), true);
        }
        arrayList.clear();
    }

    public void A0N(FbUserSession fbUserSession) throws Resources.NotFoundException {
        C40994JaO c40994JaO = this.A0W;
        c40994JaO.A03.A01(this.A0Z);
        C40911JXo c40911JXo = this.A0Q;
        if (c40911JXo != null) {
            this.A0a = C42041JuR.A05(c40911JXo.A01);
            this.A0n = false;
        }
        ViewGroup viewGroup = this.A0C;
        viewGroup.clearFocus();
        viewGroup.removeAllViews();
        int size = c40994JaO.A06.size();
        for (int i = 0; i < size; i++) {
            Layer layerA01 = c40994JaO.A01(i);
            Map map = this.A0f;
            if (map.containsKey(c40994JaO.A01(i))) {
                Object obj = map.get(layerA01);
                Preconditions.checkNotNull(obj);
                ((AbstractC42001JtZ) obj).A0G();
            }
            if (layerA01 != null && fbUserSession != null) {
                A0D(this, layerA01, true);
            }
        }
        ImmutableList immutableList = c40994JaO.A01;
        if (immutableList != null) {
            A0E(this, immutableList, null);
        }
        viewGroup.setOnTouchListener(new ViewOnTouchListenerC42247K0e(this));
        Context context = this.A08;
        this.A09 = new GestureDetector(context, new C37219Hkb(fbUserSession, this));
        C39257Ikb c39257Ikb = new C39257Ikb(this);
        C24750yX.A0G(context, 1);
        JYP jyp = new JYP(context, c39257Ikb);
        this.A0c = jyp;
        jyp.A0B = false;
        C41658JlH c41658JlH = new C41658JlH(this);
        C40241J6e c40241J6e = new C40241J6e();
        c40241J6e.A0F = c41658JlH;
        Resources resources = context.getResources();
        c40241J6e.A0D = AbstractC36436HSr.A08(resources);
        c40241J6e.A0B = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19009e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0V = c40241J6e;
    }

    public boolean A0O() {
        return !this.A0d.isEmpty() && this.A0d.size() == 1 && (A08(this, 0) instanceof C38787IZp) && ((C38787IZp) A08(this, 0)).A0A;
    }

    public boolean A0P() {
        return !this.A0d.isEmpty() && this.A0d.size() == 1 && (A08(this, 0) instanceof C38788IZq) && ((AbstractC38804IaJ) A08(this, 0)).A0P();
    }

    public boolean A0Q() {
        return this.A0d.size() == 1 && (A08(this, 0) instanceof C38786IZo) && ((InteractiveStickerLayer) ((C38786IZo) A08(this, 0)).A04).A00;
    }

    public boolean A0R() {
        return !this.A0d.isEmpty() && this.A0d.size() == 1 && (A08(this, 0) instanceof C38805IaK) && ((C38805IaK) A08(this, 0)).A0H;
    }

    public boolean A0S() {
        return !this.A0d.isEmpty() && this.A0d.size() == 1 && (A08(this, 0) instanceof C38806IaL) && ((C38806IaL) A08(this, 0)).A0E;
    }

    public boolean A0T(TextLayer textLayer) {
        C40224J5n c40224J5n;
        if (A0I(textLayer) == null || (c40224J5n = ((C38806IaL) A0I(textLayer)).A08) == null) {
            return false;
        }
        Editable text = c40224J5n.A01.getText();
        return ((C42161Jyg[]) text.getSpans(0, text.length(), C42161Jyg.class)).length > 0;
    }
}
