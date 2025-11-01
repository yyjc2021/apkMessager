package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Platform;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.GtS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35503GtS implements HR6 {
    public C35505GtU A00;
    public String A01;
    public final H5C A02;
    public final FbUserSession A03;

    public C35503GtS(FbUserSession fbUserSession, H5C h5c) {
        this.A03 = fbUserSession;
        this.A02 = h5c;
    }

    @Override // p000X.HR6
    public List AZq() {
        return this.A02.attachments;
    }

    @Override // p000X.HR6
    public String Ac1() {
        return this.A02.body;
    }

    @Override // p000X.HR6
    public Map AiT() {
        return this.A02.data;
    }

    @Override // p000X.HR6
    public HR9 AzY() {
        C35505GtU c35505GtU = this.A00;
        if (c35505GtU != null) {
            return c35505GtU;
        }
        H5E h5e = this.A02.messageMetadata;
        C35505GtU c35505GtU2 = new C35505GtU();
        c35505GtU2.A00 = h5e;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c35505GtU2;
        return c35505GtU2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    @Override // p000X.HR6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String Azo() {
        String strOptString;
        String str = this.A01;
        if (str != null) {
            return str;
        }
        Map map = this.A02.data;
        if (map != null) {
            String strA0c = AnonymousClass001.A0c("message_source_data", map);
            if (Platform.stringIsNullOrEmpty(strA0c)) {
                strOptString = null;
            } else {
                try {
                    strOptString = C18N.A18(strA0c).optString("message_source");
                } catch (JSONException e) {
                    C18960nH.A0H("DeltaNewMessageWrapper", "Error parsing message source data", e);
                }
                if (Platform.stringIsNullOrEmpty(strOptString)) {
                    strOptString = null;
                }
            }
        }
        this.A01 = strOptString;
        return strOptString;
    }

    @Override // p000X.HR6
    public Long BFj() {
        return this.A02.stickerId;
    }

    @Override // p000X.HR6
    public EnumC182298hz BLI() {
        return this.A02.ttl;
    }

    @Override // p000X.HR6
    public String BM1() {
        return this.A02.messageMetadata.unsendType;
    }
}
