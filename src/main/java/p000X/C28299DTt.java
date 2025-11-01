package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.PointEditor;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.DTt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28299DTt implements InterfaceC55955RtB {
    public final C273418w A00;
    public final FbUserSession A01;
    public final String A02;

    @NeverInline
    public C28299DTt(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = str;
        this.A00 = AbstractC22354AkF.A0B();
    }

    @Override // p000X.InterfaceC55955RtB
    public /* synthetic */ void AUz(Map map, long j) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            flowAnnotate(j, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
    }

    @Override // p000X.InterfaceC55955RtB
    public void AV2(long j) {
        AbstractC93744aC.A0O(this.A00).flowEndCancel(j, "startUserFlowLogging called twice");
    }

    @Override // p000X.InterfaceC55955RtB
    public void AV4(String str, Map map, long j) {
        C24750yX.A0G(str, 1);
        PointEditor pointEditorMarkPointWithEditor = AbstractC93744aC.A0O(this.A00).markPointWithEditor(j, str);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            pointEditorMarkPointWithEditor.addPointData(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        pointEditorMarkPointWithEditor.markerEditingCompleted();
    }

    @Override // p000X.InterfaceC55955RtB
    public long AV5(int i) {
        C0M4 c0m4 = this.A00.A00;
        long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(i);
        C18O.A1I(AbstractC22355AkG.A0b(c0m4), this.A02, jGenerateNewFlowId, false);
        return jGenerateNewFlowId;
    }

    @Override // p000X.InterfaceC55955RtB
    public void flowAnnotate(long j, String str, String str2) {
        C18P.A1I(str, str2);
        AbstractC93744aC.A0O(this.A00).flowAnnotate(j, str, str2);
    }

    @Override // p000X.InterfaceC55955RtB
    public void flowEndSuccess(long j) {
        AbstractC22360AkL.A1A(this.A00, j);
    }
}
