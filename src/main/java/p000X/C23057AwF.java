package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.meta.metaai.aistudio.immersivethread.embodiment.render.AlphaMaskTextureViewRenderer;
import com.meta.metaai.aistudio.immersivethread.view.StackedMediaView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.AwF */
/* loaded from: classes6.dex */
public final class C23057AwF extends FrameLayout implements InterfaceC30153EAn {
    public Cxg A00;
    public C23046Aw0 A01;
    public D5Y A02;
    public StackedMediaView A03;

    @Override // p000X.InterfaceC30153EAn
    public void AAZ(Function0 function0) {
        List<C26216CYx> list;
        D5Y d5y = this.A02;
        if (d5y == null || (list = d5y.A01) == null) {
            list = C17700kr.A00;
        }
        for (C26216CYx c26216CYx : list) {
            Context contextA0B = AbstractC93734aB.A0B(this);
            C51390OsK c51390OsK = new C51390OsK(contextA0B, null, 0);
            c51390OsK.A02 = C29632Dvn.A00;
            AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer = new AlphaMaskTextureViewRenderer(contextA0B, null, 0);
            c51390OsK.A01 = alphaMaskTextureViewRenderer;
            c51390OsK.addView(alphaMaskTextureViewRenderer, new FrameLayout.LayoutParams(-1, -1));
            TextView textView = new TextView(contextA0B);
            textView.setTextColor(-1);
            textView.setTextSize(2, 14.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setGravity(17);
            Resources resources = textView.getResources();
            textView.setPadding((int) AbstractC165617oR.A00(resources, 8.0f), (int) AbstractC165617oR.A00(resources, 4.0f), (int) AbstractC165617oR.A00(resources, 8.0f), (int) AbstractC165617oR.A00(resources, 4.0f));
            c51390OsK.A00 = textView;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388659;
            Resources resources2 = c51390OsK.getResources();
            layoutParams.setMargins((int) AbstractC165617oR.A00(resources2, 8.0f), (int) AbstractC165617oR.A00(resources2, 8.0f), 0, 0);
            c51390OsK.addView(textView, layoutParams);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer2 = c51390OsK.A01;
            String str = c26216CYx.A01;
            C24750yX.A0G(str, 0);
            c51390OsK.A00.setText(str);
            D5Y d5y2 = this.A02;
            if (d5y2 != null) {
                c51390OsK.A01.A03(d5y2.A04, d5y2.A06);
            }
            c51390OsK.setVisibility(0);
            c51390OsK.setAlpha(1.0f);
            c51390OsK.A01.A01();
            c51390OsK.A01.A02();
            C43757Kkf c43757Kkf = new C43757Kkf(this, 42);
            c51390OsK.A02 = c43757Kkf;
            c51390OsK.A01.A01 = c43757Kkf;
            Cxg cxg = this.A00;
            if (cxg != null) {
                cxg.A01(alphaMaskTextureViewRenderer2, c26216CYx.A00);
            }
            this.A01.A00(c51390OsK, c26216CYx.A00);
        }
    }

    @Override // p000X.InterfaceC30153EAn
    public void AO6() {
        this.A01.removeAllViews();
    }

    @Override // p000X.InterfaceC30153EAn
    public void Cbw() {
    }

    @Override // p000X.InterfaceC30153EAn
    public void Chp(Runnable runnable) {
        super.post(runnable);
    }

    @Override // p000X.InterfaceC30153EAn
    public void DHs(D5Z d5z) {
    }
}
