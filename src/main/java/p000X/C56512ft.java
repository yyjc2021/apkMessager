package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;

/* renamed from: X.2ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56512ft extends C48U {
    public final FbUserSession A00;
    public final MontageBucketPreview A01;
    public final Note A02;
    public final User A03;

    public C56512ft(FbUserSession fbUserSession, StaticUnitConfig staticUnitConfig, MontageBucketPreview montageBucketPreview, Note note, User user) {
        super(null, staticUnitConfig);
        this.A00 = fbUserSession;
        this.A03 = user;
        this.A02 = note;
        this.A01 = montageBucketPreview;
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public long A00() {
        C24750yX.A0C(((C48U) this).A00.A03);
        return C0CV.A00(r1, this.A03.A17);
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public String A01() {
        String str = ((C48U) this).A00.A03;
        C24750yX.A0C(str);
        return AbstractC10760Rg.A0b(str, this.A03.A17, ':');
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    @Override // p000X.C48U, p000X.AbstractC877946x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C29I c29i) {
        String str;
        super.A02(c29i);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put("item_presence", "close_connection");
        Note note = this.A02;
        MontageBucketPreview montageBucketPreview = this.A01;
        if (note == null) {
            if (montageBucketPreview != null) {
                str = "9";
            }
            if (montageBucketPreview != null) {
                builder.put("mt", montageBucketPreview.A0B ? "unseen" : "seen");
                builder.put("story_id", String.valueOf(montageBucketPreview.A04.A03));
            }
            ImmutableMap immutableMapBuild = builder.build();
            C24750yX.A0C(immutableMapBuild);
            c29i.A03 = immutableMapBuild;
        }
        str = montageBucketPreview != null ? "38" : "26";
        builder.put("item_type", str);
        if (note != null) {
            ArrayList arrayListA00 = AbstractC82943sz.A00(this.A00, note.A0C, note.A0F, note.A0M, !note.A0N.isEmpty());
            C2L6 c2l6 = new C2L6(C38941mF.A00);
            c2l6.A0o("note_id", note.A05);
            if (arrayListA00 != null && !arrayListA00.isEmpty()) {
                c2l6.A0i(C0FA.A0A(arrayListA00), "note_content_types");
            }
            builder.put("note", c2l6.toString());
        }
        if (montageBucketPreview != null) {
        }
        ImmutableMap immutableMapBuild2 = builder.build();
        C24750yX.A0C(immutableMapBuild2);
        c29i.A03 = immutableMapBuild2;
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A07;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "CLOSE_CONNECTION";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (interfaceC877646s instanceof C56512ft) {
            return Objects.equal(this.A03, ((C56512ft) interfaceC877646s).A03);
        }
        return false;
    }

    public int hashCode() {
        return this.A03.hashCode();
    }
}
