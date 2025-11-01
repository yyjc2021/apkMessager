package p000X;

import android.content.Context;
import android.widget.ProgressBar;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pf */
/* loaded from: classes5.dex */
public final class C196869Pf extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HRG A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MediaResource A02;

    public C196869Pf() {
        super("VideoUploadProgressComponent");
    }

    public static C9JR A05(C41681s6 c41681s6) {
        C196869Pf c196869Pf = new C196869Pf();
        C9JR c9jr = new C9JR(c196869Pf, c41681s6, 0, 0);
        c9jr.A03 = new String[]{"color", "mediaResource", "mediaUploadManager"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c9jr.A02 = bitSetA1D;
        c9jr.A01 = c196869Pf;
        c9jr.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9jr;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        Lifecycle lifecycle;
        C9W3 c9w3 = (C9W3) obj;
        HRG hrg = this.A01;
        MediaResource mediaResource = this.A02;
        int i = this.A00;
        C18Q.A0W(c9w3, hrg, mediaResource);
        c9w3.A03 = hrg;
        c9w3.A04 = mediaResource;
        if (c9w3.A00()) {
            c9w3.A00.setProgress(0);
        } else {
            C4EB c4eb = c9w3.A01;
            if (!c4eb.BaV()) {
                c4eb.Cm1();
            }
            MediaResource mediaResource2 = c9w3.A04;
            HRG hrg2 = c9w3.A03;
            c9w3.A00.setProgress((int) Math.min(100.0d, (hrg2 != null ? hrg2.B7l(mediaResource2) : 0.0d) * 100.0d));
            LifecycleOwner lifecycleOwner = (LifecycleOwner) AnonymousClass039.A00(c9w3.getContext(), LifecycleOwner.class);
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(c9w3);
            }
        }
        c9w3.setColor(i);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        Lifecycle lifecycle;
        C9W3 c9w3 = (C9W3) obj;
        C24750yX.A0G(c9w3, 1);
        c9w3.A04 = null;
        c9w3.A00.setProgress(0);
        C4EB c4eb = c9w3.A01;
        if (c4eb.BaV()) {
            c4eb.DGl();
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) AnonymousClass039.A00(c9w3.getContext(), LifecycleOwner.class);
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.removeObserver(c9w3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0022, code lost:
    
        if (r1.equals(r0) == false) goto L39;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C196869Pf c196869Pf = (C196869Pf) c1gb;
                if (this.A00 == c196869Pf.A00) {
                    MediaResource mediaResource = this.A02;
                    MediaResource mediaResource2 = c196869Pf.A02;
                    if (mediaResource == null) {
                        if (mediaResource2 != null) {
                            return false;
                        }
                    }
                    HRG hrg = this.A01;
                    HRG hrg2 = c196869Pf.A01;
                    if (hrg != null) {
                        if (!hrg.equals(hrg2)) {
                            return false;
                        }
                    } else if (hrg2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C9W3 c9w3 = new C9W3(context);
        C49Y c49y = (C49Y) C28231Dh.A01(context, 65619);
        c9w3.A02 = c49y;
        c9w3.setContentView(C01932._name_removed__res_0x7f1e07f3);
        c9w3.A00 = (ProgressBar) AbstractC07540Bh.A02(c9w3, R.id._name_removed__res_0x7f0b1226);
        C21300AGg c21300AGg = new C21300AGg(c9w3, 7);
        C21300AGg c21300AGg2 = new C21300AGg(c9w3, 6);
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        c1Dq.A05(c21300AGg, AbstractC93724aA.A00(75));
        c1Dq.A05(c21300AGg2, AbstractC93724aA.A00(74));
        c9w3.A01 = c1Dq.A02();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9w3;
    }
}
