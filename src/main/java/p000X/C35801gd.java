package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;

/* renamed from: X.1gd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35801gd extends C48U {
    public final FbUserSession A00;
    public final MontageBucketPreview A01;
    public final NoteWithUserInfo A02;

    public C35801gd(FbUserSession fbUserSession, StaticUnitConfig staticUnitConfig, MontageBucketPreview montageBucketPreview, NoteWithUserInfo noteWithUserInfo) {
        super(null, staticUnitConfig);
        this.A00 = fbUserSession;
        this.A02 = noteWithUserInfo;
        this.A01 = montageBucketPreview;
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public void A02(C29I c29i) {
        Note note;
        super.A02(c29i);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        NoteWithUserInfo noteWithUserInfo = this.A02;
        builder.put("item_type", ((noteWithUserInfo != null ? noteWithUserInfo.A00 : null) == null || this.A01 == null) ? (noteWithUserInfo == null || noteWithUserInfo.A00 == null) ? "25" : "39" : "38");
        if (noteWithUserInfo != null && (note = noteWithUserInfo.A00) != null) {
            ArrayList arrayListA00 = AbstractC82943sz.A00(this.A00, note.A0C, note.A0F, note.A0M, !note.A0N.isEmpty());
            C2L6 c2l6 = new C2L6(C38941mF.A00);
            c2l6.A0o("note_id", note.A05);
            if (arrayListA00 != null && !arrayListA00.isEmpty()) {
                c2l6.A0i(C0FA.A0A(arrayListA00), "note_content_types");
            }
            builder.put("note", c2l6.toString());
        }
        MontageBucketPreview montageBucketPreview = this.A01;
        if (montageBucketPreview != null) {
            builder.put("story_id", String.valueOf(montageBucketPreview.A04.A03));
        }
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        c29i.A03 = immutableMapBuild;
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A1G;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "STATUS_COMPOSE_ITEM";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C35801gd)) {
            return false;
        }
        MontageBucketPreview montageBucketPreview = this.A01;
        Long lValueOf = montageBucketPreview != null ? Long.valueOf(montageBucketPreview.A04.A03) : null;
        MontageBucketPreview montageBucketPreview2 = ((C35801gd) interfaceC877646s).A01;
        return C24750yX.areEqual(lValueOf, montageBucketPreview2 != null ? Long.valueOf(montageBucketPreview2.A04.A03) : null);
    }
}
