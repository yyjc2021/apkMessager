package p000X;

import com.facebook.messaging.montage.forked.model.viewer.StoryViewerOverlayTracker;
import com.facebook.messaging.montage.viewer.viewcontroller.model.MontageViewerPageFragmentModel;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class EHX {
    public StoryViewerOverlayTracker A00;
    public String A01;
    public Set A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public EHX(MontageViewerPageFragmentModel montageViewerPageFragmentModel) {
        this.A02 = new HashSet();
        this.A01 = montageViewerPageFragmentModel.A01;
        this.A03 = montageViewerPageFragmentModel.A03;
        this.A04 = montageViewerPageFragmentModel.A04;
        this.A05 = montageViewerPageFragmentModel.A05;
        this.A06 = montageViewerPageFragmentModel.A06;
        this.A07 = montageViewerPageFragmentModel.A07;
        this.A08 = montageViewerPageFragmentModel.A08;
        this.A09 = montageViewerPageFragmentModel.A09;
        this.A0A = montageViewerPageFragmentModel.A0A;
        this.A0B = montageViewerPageFragmentModel.A0B;
        this.A0C = montageViewerPageFragmentModel.A0C;
        this.A0D = montageViewerPageFragmentModel.A0D;
        this.A00 = montageViewerPageFragmentModel.A00;
        this.A02 = new HashSet(montageViewerPageFragmentModel.A02);
    }

    public EHX() {
        this.A02 = AnonymousClass001.A0x();
        this.A01 = "";
    }
}
