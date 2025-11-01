package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.bloks.components.bkcomponentsvideo.subtitle.BKBloksSubtitlePlugin;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.subtitles.views.FbSubtitleView;

/* loaded from: classes8.dex */
public abstract class HZL extends C7Lo {
    public C6J9 A00;
    public boolean A01;
    public final ViewStub A02;

    public HZL(Context context) {
        super(context, null, 0);
        A0D(A0k());
        ViewStub viewStub = (ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b11ca);
        this.A02 = viewStub;
        viewStub.setLayoutResource(A0j());
        this.A01 = false;
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        throw C0RU.createAndThrow();
    }

    public int A0j() {
        return this instanceof C39160Ihg ? C01932._name_removed__res_0x7f1e073e : C01932._name_removed__res_0x7f1e076b;
    }

    public int A0k() {
        return this instanceof BKBloksSubtitlePlugin ? C01932._name_removed__res_0x7f1e076c : C01932._name_removed__res_0x7f1e0765;
    }

    public void A0l(View view) {
        if (!(this instanceof C39160Ihg)) {
            ((BKBloksSubtitlePlugin) this).A03 = (FbSubtitleView) view.findViewById(R.id._name_removed__res_0x7f0b15d6);
        } else {
            LithoView lithoView = (LithoView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b14f0);
            lithoView.setVisibility(8);
            ((C39160Ihg) this).A03 = lithoView;
        }
    }

    public final boolean A0m() {
        if (!this.A01 && A0n(this.A00)) {
            View viewInflate = this.A02.inflate();
            if (viewInflate == null) {
                throw AnonymousClass001.A0O();
            }
            this.A0K.add(viewInflate);
            A0l(viewInflate);
            this.A01 = true;
        }
        return this.A01;
    }

    public boolean A0n(C6J9 c6j9) {
        if (!(this instanceof C39160Ihg)) {
            return (c6j9 != null && c6j9.A04()) || ((BKBloksSubtitlePlugin) this).A02 != null;
        }
        C56521SCc c56521SCcA00 = AbstractC41117JcQ.A00(c6j9);
        if (c56521SCcA00 != null) {
            return AbstractC41117JcQ.A01(c56521SCcA00);
        }
        return false;
    }
}
