package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GQV {
    public static final ImmutableMap A04;
    public Context A00;
    public final C51S A01;
    public final C5RB A02;
    public final C5R0 A03;

    static {
        ImmutableMap.Builder builderA15 = ECF.A15();
        builderA15.put(EnumC32573FPx.FOLDER_INVALID, "invalid");
        builderA15.put(EnumC32573FPx.FOLDER_INBOX, "inbox");
        builderA15.put(EnumC32573FPx.FOLDER_OTHER, "other");
        A04 = ECF.A16(builderA15, EnumC32573FPx.FOLDER_SPAM, "spam");
    }

    public GQV() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A01 = (C51S) C28231Dh.A01(contextA00, 65901);
        this.A03 = (C5R0) C272118f.A01(49656);
        this.A02 = (C5RB) C272118f.A01(49663);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AttachmentImageMap A00(GQV gqv, String str, String str2, Map map) {
        C2d6 c2d6;
        if (map == null || map.isEmpty()) {
            return null;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            Number number = (Number) itA0v.next();
            C5R0 c5r0 = gqv.A03;
            int iIntValue = number.intValue();
            int iA02 = c5r0.A02(iIntValue);
            int iA01 = c5r0.A01(iIntValue);
            if (iA02 != -1 && iA01 != -1) {
                ImageUrl imageUrl = new ImageUrl(iA01, AnonymousClass001.A0c(number, map), iA02);
                if (iIntValue >= 0) {
                    boolean z = iIntValue <= 4;
                    Preconditions.checkState(z);
                    if (iIntValue == 0) {
                        c2d6 = C2d6.A02;
                    } else if (iIntValue == 1) {
                        c2d6 = C2d6.A03;
                    } else if (iIntValue == 2) {
                        c2d6 = C2d6.A04;
                    } else if (iIntValue == 3) {
                        c2d6 = C2d6.A05;
                    } else {
                        if (iIntValue != 4) {
                            throw new IllegalArgumentException();
                        }
                        c2d6 = C2d6.A01;
                    }
                    mapA0w.put(c2d6, imageUrl);
                }
            }
        }
        AttachmentImageMap attachmentImageMap = new AttachmentImageMap(C8VT.A00(str2), mapA0w);
        if (AbstractC131116Eu.A01(attachmentImageMap)) {
            return attachmentImageMap;
        }
        C18N.A0I(gqv.A02.A01).DBI("sync_bad_cdn_attachment_info", AbstractC131116Eu.A00(attachmentImageMap, str));
        return null;
    }

    public ThreadKey A01(C35827H3r c35827H3r) {
        Long l = c35827H3r.otherUserFbId;
        return l != null ? this.A01.A02(l.longValue()) : ThreadKey.A0A(c35827H3r.threadFbId.longValue());
    }

    public ImmutableList A02(List list) {
        if (list == null || list.isEmpty()) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builderA0x.add((Object) A01((C35827H3r) it.next()));
        }
        return builderA0x.build();
    }
}
