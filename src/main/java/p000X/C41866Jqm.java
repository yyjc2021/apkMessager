package p000X;

import android.view.View;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.orca.R;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jqm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41866Jqm {
    public static final K2G A00(String str, int i) {
        K2G k2g = new K2G();
        k2g.A00 = i;
        k2g.A03 = str;
        k2g.A01 = AbstractC36440HSv.A0I(C0PO.A04);
        k2g.A02 = AbstractC36440HSv.A0I(AnonymousClass001.A0K());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return k2g;
    }

    public static final K2F A01(String str) {
        JA1 ja1A00 = AbstractC41000JaX.A00(C0PO.A04);
        K2F k2f = new K2F();
        k2f.A01 = str;
        k2f.A00 = AbstractC36440HSv.A0I(ja1A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return k2f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C41641Jkx A02(InterfaceC10960Sg interfaceC10960Sg) {
        C41641Jkx c41641Jkx;
        Boolean bool;
        View view;
        View view2 = (View) interfaceC10960Sg.AHs(AndroidCompositionLocals_androidKt.A02);
        WeakHashMap weakHashMap = C41641Jkx.A0O;
        synchronized (weakHashMap) {
            Object obj = weakHashMap.get(view2);
            Object obj2 = obj;
            if (obj == null) {
                C41641Jkx c41641Jkx2 = new C41641Jkx();
                c41641Jkx2.A01 = A00("captionBar", 4);
                K2G k2gA00 = A00("displayCutout", 128);
                c41641Jkx2.A02 = k2gA00;
                K2G k2gA002 = A00("ime", 8);
                c41641Jkx2.A03 = k2gA002;
                K2G k2gA003 = A00("mandatorySystemGestures", 32);
                c41641Jkx2.A04 = k2gA003;
                c41641Jkx2.A05 = A00("navigationBars", 2);
                c41641Jkx2.A06 = A00("statusBars", 1);
                K2G k2gA004 = A00("systemBars", 7);
                c41641Jkx2.A07 = k2gA004;
                K2G k2gA005 = A00("systemGestures", 16);
                c41641Jkx2.A08 = k2gA005;
                K2G k2gA006 = A00("tappableElement", 64);
                c41641Jkx2.A09 = k2gA006;
                JA1 ja1A00 = AbstractC41000JaX.A00(C0PO.A04);
                K2F k2f = new K2F();
                k2f.A01 = "waterfall";
                k2f.A00 = AbstractC36440HSv.A0I(ja1A00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41641Jkx2.A0I = k2f;
                TZE tze = new TZE(new TZE(k2gA004, k2gA002), k2gA00);
                c41641Jkx2.A0K = tze;
                TZE tze2 = new TZE(new TZE(new TZE(k2gA006, k2gA003), k2gA005), k2f);
                c41641Jkx2.A0L = tze2;
                c41641Jkx2.A0J = new TZE(tze, tze2);
                c41641Jkx2.A0B = A01("captionBarIgnoringVisibility");
                c41641Jkx2.A0E = A01("navigationBarsIgnoringVisibility");
                c41641Jkx2.A0F = A01("statusBarsIgnoringVisibility");
                c41641Jkx2.A0G = A01("systemBarsIgnoringVisibility");
                c41641Jkx2.A0H = A01("tappableElementIgnoringVisibility");
                c41641Jkx2.A0D = A01("imeAnimationTarget");
                c41641Jkx2.A0C = A01("imeAnimationSource");
                Object parent = view2.getParent();
                Object tag = null;
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    tag = view.getTag(R.id._name_removed__res_0x7f0b0561);
                }
                boolean zBooleanValue = (!(tag instanceof Boolean) || (bool = (Boolean) tag) == null) ? 0 : bool.booleanValue();
                c41641Jkx2.A0M = zBooleanValue;
                RunnableC37413Hq6 runnableC37413Hq6 = new RunnableC37413Hq6(!zBooleanValue);
                runnableC37413Hq6.A00 = c41641Jkx2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41641Jkx2.A0A = runnableC37413Hq6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                weakHashMap.put(view2, c41641Jkx2);
                obj2 = c41641Jkx2;
            }
            c41641Jkx = (C41641Jkx) obj2;
        }
        boolean zAEi = interfaceC10960Sg.AEi(c41641Jkx) | interfaceC10960Sg.AEi(view2);
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (zAEi || objA0G == C10950Sf.A00) {
            objA0G = new C43230KbH(view2, c41641Jkx, 1);
            C11000Sk.A0n(c11000Sk, objA0G);
        }
        TUE.A01(interfaceC10960Sg, c41641Jkx, (Function1) objA0G);
        return c41641Jkx;
    }
}
