package com.facebook.litho;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import com.facebook.rendercore.text.RCTextView;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC18130li;
import p000X.AbstractC48391N2e;
import p000X.AbstractC63612uM;
import p000X.AbstractC64162vT;
import p000X.AbstractC90734Lh;
import p000X.AnonymousClass001;
import p000X.AnonymousClass260;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18P;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C42051so;
import p000X.C42131sw;
import p000X.C46922MWl;
import p000X.C4AC;
import p000X.C4UH;
import p000X.C50372Jt;
import p000X.C51062Nr;
import p000X.C51072Ns;
import p000X.C91114Nd;
import p000X.NMA;

/* loaded from: classes3.dex */
public final class LithoViewTestHelper {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017a  */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r23v2, types: [X.0kr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C51062Nr c51062Nr, DebugComponentDescriptionHelper$ExtraDescription debugComponentDescriptionHelper$ExtraDescription, StringBuilder sb, int i, int i2, int i3, boolean z, boolean z2) throws IllegalAccessException, JSONException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ?? arrayList;
        C1GB c1gb;
        Rect rect;
        int primaryHorizontal;
        int lineBottom;
        C42051so c42051so;
        AbstractC48391N2e abstractC48391N2eA02;
        Object objA00;
        Object obj;
        C42131sw c42131sw;
        C1GB c1gb2;
        String str;
        for (int i4 = 0; i4 < i; i4++) {
            sb.append("  ");
        }
        C24750yX.A0G(c51062Nr, 0);
        sb.append("litho.");
        sb.append(c51062Nr.A03().getSimpleName());
        sb.append('{');
        sb.append(Integer.toHexString(c51062Nr.hashCode()));
        BaseMountingView baseMountingViewA02 = c51062Nr.A02();
        int i5 = c51062Nr.A01;
        C4AC c4ac = i5 == 0 ? new C4AC(c51062Nr.A06) : null;
        AbstractC90734Lh.A02(baseMountingViewA02, c4ac, sb);
        sb.append(' ');
        Rect rectA00 = c51062Nr.A00();
        sb.append(rectA00.left - i2);
        sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sb.append(rectA00.top - i3);
        sb.append("-");
        sb.append(rectA00.right - i2);
        sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sb.append(rectA00.bottom - i3);
        if (i5 == 0 && (str = c51062Nr.A07.A0a) != null && str.length() != 0) {
            sb.append(" litho:id/");
            String strReplace = str.replace(' ', '_');
            C24750yX.A0C(strReplace);
            sb.append(strReplace);
        }
        BaseMountingView baseMountingViewA022 = c51062Nr.A02();
        if (baseMountingViewA022 != null && (c42131sw = baseMountingViewA022.A0J) != null) {
            int iA01 = c42131sw.A05.A01();
            int i6 = 0;
            while (true) {
                if (i6 >= iA01) {
                    break;
                }
                C50372Jt c50372JtA0A = c42131sw.A0A(i6);
                if (c50372JtA0A != null && (c1gb2 = AbstractC63612uM.A00(c50372JtA0A.A01).A03) != null && c1gb2.mId == c51062Nr.A03().mId) {
                    Object obj2 = c50372JtA0A.A04;
                    StringBuilder sb2 = new StringBuilder();
                    if (obj2 instanceof TextContent) {
                        Iterator it = ((TextContent) obj2).BIb().iterator();
                        while (it.hasNext()) {
                            sb2.append((CharSequence) it.next());
                        }
                    } else if (obj2 instanceof TextView) {
                        sb2.append(((TextView) obj2).getText());
                    }
                    if (sb2.length() > 0) {
                        String string = sb2.toString();
                        if (string != null && string.length() != 0) {
                            sb.append(" text=\"");
                            sb.append(AbstractC90734Lh.A00(string, 200));
                            sb.append("\"");
                        }
                    }
                }
                i6++;
            }
        }
        if (z2) {
            JSONObject jSONObjectA01 = AbstractC90734Lh.A01(c51062Nr.A03());
            if (jSONObjectA01.length() > 0) {
                sb.append(" props=\"");
                AnonymousClass001.A1H(sb, jSONObjectA01);
                sb.append("\"");
            }
        }
        if (debugComponentDescriptionHelper$ExtraDescription != null) {
            JSONObject jSONObjectA012 = AbstractC90734Lh.A01(c51062Nr.A03());
            AbstractC64162vT abstractC64162vTA00 = ((AnonymousClass260) c51062Nr.A07.A0u.get(i5)).A00();
            if (abstractC64162vTA00 != null) {
                try {
                    Field declaredField = abstractC64162vTA00.getClass().getDeclaredField("logContext");
                    declaredField.setAccessible(true);
                    obj = declaredField.get(abstractC64162vTA00);
                } catch (IllegalAccessException | NoSuchFieldException unused) {
                }
                if (obj instanceof NMA) {
                    NMA nma = (NMA) obj;
                    if (nma == null) {
                        try {
                            Field declaredField2 = abstractC64162vTA00.getClass().getDeclaredField("ownKey");
                            declaredField2.setAccessible(true);
                            Object obj3 = declaredField2.get(abstractC64162vTA00);
                            if (obj3 instanceof NMA) {
                                nma = (NMA) obj3;
                                if (nma != null) {
                                    objA00 = abstractC48391N2eA02.A00();
                                    if (objA00 instanceof C46922MWl) {
                                        jSONObjectA012.put("tracking-node", objA00.toString());
                                    }
                                }
                            }
                        } catch (IllegalAccessException | NoSuchFieldException unused2) {
                        }
                    } else if (nma != null && (abstractC48391N2eA02 = nma.A02("type")) != null) {
                        objA00 = abstractC48391N2eA02.A00();
                        if ((objA00 instanceof C46922MWl) && objA00 != null) {
                            try {
                                jSONObjectA012.put("tracking-node", objA00.toString());
                            } catch (JSONException e) {
                                C18960nH.A0H("LogContextTrackingNodeDumper", "unable to add tracking node info", e);
                            }
                        }
                    }
                }
            }
            if (jSONObjectA012.length() > 0) {
                sb.append(" props=\"");
                AnonymousClass001.A1H(sb, jSONObjectA012);
                sb.append("\"");
            }
        }
        if (!z && c4ac != null && (c42051so = c4ac.A01.A0M) != null && c42051so.A0K != null) {
            sb.append(" [clickable]");
        }
        sb.append('}');
        sb.append("\n");
        BaseMountingView baseMountingViewA023 = c51062Nr.A02();
        if (baseMountingViewA023 == null) {
            arrayList = C17700kr.A00;
        } else {
            arrayList = new ArrayList();
            C42131sw c42131sw2 = baseMountingViewA023.A0J;
            int iA012 = c42131sw2.A05.A01();
            for (int i7 = 0; i7 < iA012; i7++) {
                C50372Jt c50372JtA0A2 = c42131sw2.A0A(i7);
                if (c50372JtA0A2 != null && (c1gb = AbstractC63612uM.A00(c50372JtA0A2.A01).A03) != null && c1gb.mId == c51062Nr.A03().mId) {
                    Object obj4 = c50372JtA0A2.A04;
                    if (obj4 instanceof TextContent) {
                        for (C91114Nd c91114Nd : ((TextContent) obj4).getItems()) {
                            ArrayList arrayList2 = new ArrayList();
                            CharSequence charSequence = c91114Nd.A03;
                            if (charSequence instanceof Spanned) {
                                Spanned spanned = (Spanned) charSequence;
                                Object[] spans = spanned.getSpans(0, charSequence.length(), Object.class);
                                if (spans == null) {
                                    C24750yX.A08();
                                    throw C0RU.createAndThrow();
                                }
                                for (Object obj5 : spans) {
                                    int spanStart = spanned.getSpanStart(obj5);
                                    int spanEnd = spanned.getSpanEnd(obj5);
                                    if (spanStart != -1 && spanEnd != -1 && spanStart != spanEnd) {
                                        arrayList2.add(new C4UH(c91114Nd.A01, c91114Nd.A02, charSequence, obj5, spanStart, spanEnd));
                                    }
                                }
                            }
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                C4UH c4uh = (C4UH) it2.next();
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                Object obj6 = c4uh.A05;
                                String strA0Y = AnonymousClass001.A0Y(obj6);
                                C24750yX.A0C(strA0Y);
                                sbA0k.append(strA0Y);
                                sbA0k.append("{");
                                String hexString = Integer.toHexString(obj6.hashCode());
                                C24750yX.A0C(hexString);
                                sbA0k.append(hexString);
                                AbstractC90734Lh.A02(baseMountingViewA023, i5 == 0 ? new C4AC(c51062Nr.A06) : null, sbA0k);
                                if (c4uh.A03.A09 == null) {
                                    rect = new Rect(0, 0, 0, 0);
                                } else {
                                    try {
                                        Layout layout = c4uh.A02;
                                        int i8 = c4uh.A01;
                                        int lineForOffset = layout.getLineForOffset(i8);
                                        int i9 = c4uh.A00;
                                        int lineForOffset2 = layout.getLineForOffset(i9);
                                        int primaryHorizontal2 = (int) layout.getPrimaryHorizontal(i8);
                                        int lineTop = layout.getLineTop(lineForOffset);
                                        if (lineForOffset == lineForOffset2) {
                                            primaryHorizontal = (int) layout.getPrimaryHorizontal(i9);
                                            lineBottom = layout.getLineBottom(lineForOffset2);
                                        } else {
                                            primaryHorizontal = (int) layout.getPrimaryHorizontal(layout.getLineEnd(lineForOffset) - 1);
                                            lineBottom = layout.getLineBottom(lineForOffset);
                                        }
                                        rect = new Rect(primaryHorizontal2, lineTop, primaryHorizontal, lineBottom);
                                    } catch (IndexOutOfBoundsException unused3) {
                                        rect = new Rect(0, 0, 0, 0);
                                    }
                                }
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append(' ');
                                sbA0k2.append(rect.left);
                                sbA0k2.append(',');
                                sbA0k2.append(rect.top);
                                sbA0k2.append('-');
                                sbA0k2.append(rect.right);
                                sbA0k2.append(',');
                                sbA0k2.append(rect.bottom);
                                AnonymousClass001.A1H(sbA0k, sbA0k2);
                                sbA0k.append(" text=\"");
                                AnonymousClass001.A1H(sbA0k, c4uh.A04.subSequence(c4uh.A01, c4uh.A00));
                                sbA0k.append("\"");
                                arrayList.add(C18P.A0n(" props=\"{\"synthetic\":true}\"", "}", sbA0k));
                            }
                        }
                    } else if (obj4 instanceof RCTextView) {
                        StringBuilder sbA0k3 = AnonymousClass001.A0k();
                        sbA0k3.append(AnonymousClass001.A0X(obj4));
                        sbA0k3.append("{");
                        sbA0k3.append(obj4.hashCode());
                        AbstractC90734Lh.A02(baseMountingViewA023, i5 == 0 ? new C4AC(c51062Nr.A06) : null, sbA0k3);
                        Rect rect2 = new Rect();
                        RCTextView rCTextView = (RCTextView) obj4;
                        rCTextView.getGlobalVisibleRect(rect2);
                        StringBuilder sbA0k4 = AnonymousClass001.A0k();
                        sbA0k4.append(' ');
                        sbA0k4.append(rect2.left);
                        sbA0k4.append(',');
                        sbA0k4.append(rect2.top);
                        sbA0k4.append('-');
                        sbA0k4.append(rect2.right);
                        sbA0k4.append(',');
                        sbA0k4.append(rect2.bottom);
                        AnonymousClass001.A1H(sbA0k3, sbA0k4);
                        sbA0k3.append(" text=\"");
                        sbA0k3.append(rCTextView.A0F);
                        arrayList.add(C18P.A0n("\"", "}", sbA0k3));
                    }
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it3);
            int i10 = i + 1;
            for (int i11 = 0; i11 < i10; i11++) {
                sb.append("  ");
            }
            sb.append(strA0h);
            sb.append("\n");
        }
        Rect rectA002 = c51062Nr.A00();
        Iterator it4 = c51062Nr.A04().iterator();
        while (it4.hasNext()) {
            A00((C51062Nr) it4.next(), debugComponentDescriptionHelper$ExtraDescription, sb, i + 1, rectA002.left, rectA002.top, z, z2);
        }
    }

    public static final TestItem findTestItem(LithoView lithoView, String str) {
        C24750yX.A0G(lithoView, 0);
        Deque dequeFindTestItems = lithoView.findTestItems(str);
        if (dequeFindTestItems.isEmpty()) {
            return null;
        }
        return (TestItem) dequeFindTestItems.getLast();
    }

    public static final Deque findTestItems(LithoView lithoView, String str) {
        C24750yX.A0I(lithoView, str);
        return lithoView.findTestItems(str);
    }

    public static final String rootInstanceToString(C51062Nr c51062Nr, boolean z, int i) throws IllegalAccessException, JSONException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int i2 = i;
        if (c51062Nr == null) {
            return "";
        }
        BaseMountingView baseMountingViewA02 = c51062Nr.A02();
        StringBuilder sb = new StringBuilder();
        if (z && baseMountingViewA02 != null) {
            i2 = 3;
            for (ViewParent parent = baseMountingViewA02.getParent(); parent != null; parent = parent.getParent()) {
                i2++;
            }
        }
        sb.append("\n");
        A00(c51062Nr, null, sb, i2, 0, 0, z, false);
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }

    public static final String viewToString(BaseMountingView baseMountingView) {
        C24750yX.A0G(baseMountingView, 0);
        return AbstractC18130li.A0A(viewToString(baseMountingView, false)).toString();
    }

    public static final String viewToStringForE2E(View view, int i, boolean z) {
        C24750yX.A0G(view, 0);
        return viewToStringForE2E(view, i, z, null);
    }

    @NeverInline
    public static final String viewToString(BaseMountingView baseMountingView, boolean z) {
        C24750yX.A0G(baseMountingView, 0);
        return rootInstanceToString(C51072Ns.A00(C51062Nr.A08, baseMountingView.A0e()), z, 0);
    }

    public static final String viewToStringForE2E(View view, int i, boolean z, DebugComponentDescriptionHelper$ExtraDescription debugComponentDescriptionHelper$ExtraDescription) throws IllegalAccessException, JSONException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C24750yX.A0G(view, 0);
        if (!(view instanceof BaseMountingView)) {
            return "";
        }
        C51072Ns c51072Ns = C51062Nr.A08;
        BaseMountingView baseMountingView = (BaseMountingView) view;
        C24750yX.A0G(baseMountingView, 0);
        C51062Nr c51062NrA00 = C51072Ns.A00(c51072Ns, baseMountingView.A0e());
        if (c51062NrA00 == null) {
            return "";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        A00(c51062NrA00, debugComponentDescriptionHelper$ExtraDescription, sbA0k, i, 0, 0, true, z);
        return C24750yX.A03(sbA0k);
    }
}
