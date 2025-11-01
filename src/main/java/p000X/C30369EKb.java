package p000X;

import com.facebook.messaging.montage.viewer.seensheet.MontageViewerSeenHeadsView;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: X.EKb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30369EKb implements HQ6 {
    public final /* synthetic */ MontageViewerSeenHeadsView A00;
    public final /* synthetic */ ImmutableList A01;
    public final /* synthetic */ Map A02;
    public final /* synthetic */ Map A03;

    public C30369EKb(MontageViewerSeenHeadsView montageViewerSeenHeadsView, ImmutableList immutableList, Map map, Map map2) {
        this.A00 = montageViewerSeenHeadsView;
        this.A02 = map;
        this.A03 = map2;
        this.A01 = immutableList;
    }

    @Override // p000X.HQ6
    public void CNr() {
        EKW ekw = this.A00.A05;
        ImmutableList immutableList = this.A01;
        Map map = this.A02;
        List listA00 = MontageViewerSeenHeadsView.A00(immutableList);
        immutableList.size();
        ekw.A0J(listA00, map, this.A03);
    }

    @Override // p000X.HQ6
    public void CNs(List list) {
    }

    @Override // p000X.HQ6
    public void CNt(List list) {
        if (list.isEmpty()) {
            return;
        }
        EKW ekw = this.A00.A05;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        Map map = this.A02;
        List listA00 = MontageViewerSeenHeadsView.A00(immutableListCopyOf);
        list.size();
        ekw.A0J(listA00, map, this.A03);
    }
}
