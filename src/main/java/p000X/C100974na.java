package p000X;

import android.database.Cursor;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.MontageThreadPreview;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C100974na {
    public static final String[] A0C = {"latest_montage_preview_message_id", "latest_montage_preview_message_type", "latest_montage_preview_attachments", "latest_montage_preview_text", "latest_montage_preview_sticker_id", "latest_montage_message_timestamp_ms", "latest_montage_preview_pending_send_attachment", "latest_montage_message_sender"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public FbUserSession A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(JTL jtl, C2MQ c2mq) {
        C2A9 c2a9;
        if (new ThreadSummary(c2mq).A0m == null) {
            Cursor cursor = jtl.A01;
            String string = cursor.getString(this.A02);
            Integer numA00 = AbstractC33158Fkv.A00(C2A9.A00(cursor.getInt(this.A04)));
            MontageThreadPreview montageThreadPreview = null;
            montageThreadPreview = null;
            if (string != null && numA00 != null) {
                long j = cursor.getLong(this.A03);
                ParticipantInfo participantInfoA0I = AbstractC93764aE.A0I(cursor, (C100664n4) this.A0B.get(), this.A00);
                int iIntValue = numA00.intValue();
                if (iIntValue == 0) {
                    c2a9 = C2A9.A0N;
                } else if (iIntValue == 2) {
                    c2a9 = C2A9.A0A;
                } else if (iIntValue == 1) {
                    c2a9 = C2A9.A0M;
                } else {
                    if (iIntValue != 3) {
                        throw C18N.A16();
                    }
                    c2a9 = C2A9.A06;
                }
                if (participantInfoA0I == null) {
                    throw AnonymousClass001.A0P("senderInfo cannot be null");
                }
                String string2 = cursor.getString(this.A06);
                String string3 = cursor.getString(this.A07);
                ImmutableList immutableListA03 = ((C100674n6) this.A09.get()).A03(cursor.getString(this.A01), string);
                Attachment attachment = immutableListA03.isEmpty() ? null : (Attachment) immutableListA03.get(0);
                ImmutableList immutableListA02 = ((C100754nE) this.A0A.get()).A02(cursor.getString(this.A05));
                montageThreadPreview = new MontageThreadPreview(attachment, c2a9, participantInfoA0I, null, immutableListA02.isEmpty() ? null : (MediaResource) immutableListA02.get(0), string, string2, string3, j);
            }
            c2mq.A0m = montageThreadPreview;
        }
    }
}
