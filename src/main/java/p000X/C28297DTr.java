package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.PointEditor;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.DTr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28297DTr implements InterfaceC55955RtB {
    public FbUserSession A00;
    public C273418w A01;
    public String A02;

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
        AbstractC93744aC.A0O(this.A01).flowEndCancel(j, "startUserFlowLogging called twice");
    }

    @Override // p000X.InterfaceC55955RtB
    public void AV4(String str, Map map, long j) {
        C24750yX.A0G(str, 1);
        PointEditor pointEditorMarkPointWithEditor = AbstractC93744aC.A0O(this.A01).markPointWithEditor(j, str);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            pointEditorMarkPointWithEditor.addPointData(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        pointEditorMarkPointWithEditor.markerEditingCompleted();
    }

    @Override // p000X.InterfaceC55955RtB
    public long AV5(int i) {
        long jGenerateNewFlowId = AbstractC93744aC.A0O(this.A01).generateNewFlowId(i);
        C18O.A1I(AbstractC93744aC.A0O(this.A01), this.A02, jGenerateNewFlowId, false);
        return jGenerateNewFlowId;
    }

    @Override // p000X.InterfaceC55955RtB
    public void flowAnnotate(long j, String str, String str2) {
        C18P.A1I(str, str2);
        AbstractC93744aC.A0O(this.A01).flowAnnotate(j, str, str2);
    }

    @Override // p000X.InterfaceC55955RtB
    public void flowEndSuccess(long j) {
        AbstractC22360AkL.A1A(this.A01, j);
    }
}
