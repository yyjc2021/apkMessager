package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteMentionEntry;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.user.model.Name;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class DWr implements InterfaceC30103E8p {
    public final Context A00;
    public final BRQ A03;
    public final EB0 A04;
    public final String A05;
    public final boolean A06;
    public final Note A07;
    public final NotePromptResponse A08;
    public final C27186CqH A09;
    public final C273418w A02 = C273518x.A00(16426);
    public final C273418w A01 = AbstractC22354AkF.A0P();

    public DWr(Context context, Note note, NotePromptResponse notePromptResponse, BRQ brq, C27186CqH c27186CqH, EB0 eb0, String str, boolean z) {
        this.A00 = context;
        this.A05 = str;
        this.A03 = brq;
        this.A04 = eb0;
        this.A06 = z;
        this.A09 = c27186CqH;
        this.A07 = note;
        this.A08 = notePromptResponse;
    }

    public static final int A00(Message message, DWr dWr) {
        if (!message.A18.isEmpty() || !message.A10.isEmpty()) {
            return 17;
        }
        if (message.A1w != null) {
            return 18;
        }
        return dWr.A06 ? 14 : 13;
    }

    @Override // p000X.InterfaceC30103E8p
    public void CvD(FbUserSession fbUserSession, Message message, ThreadKey threadKey, NavigationTrigger navigationTrigger, InterfaceC164647mX interfaceC164647mX, String str) throws JSONException, NumberFormatException {
        String strA0o;
        int i;
        Message messageA0g;
        Long lValueOf;
        Boolean bool;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC165637oT.A1P(interfaceC164647mX, message, navigationTrigger);
        C24750yX.A0G(str, 5);
        NotePromptResponse notePromptResponse = this.A08;
        if (notePromptResponse != null) {
            NotePrompt notePrompt = notePromptResponse.A02;
            String str2 = notePrompt.A08;
            int length = str2.length() + 1;
            JSONObject jSONObject = new JSONObject();
            Integer numValueOf = Integer.valueOf(length);
            try {
                if (numValueOf == null) {
                    AbstractC93734aB.A1Z("length", jSONObject);
                } else {
                    jSONObject.put("length", length);
                }
            } catch (JSONException unused) {
            }
            try {
                jSONObject.put("offset", 0);
            } catch (JSONException unused2) {
            }
            Name name = notePrompt.A06.A0a;
            int length2 = name.A00().length() + 1;
            JSONObject jSONObject2 = new JSONObject();
            try {
                if (Integer.valueOf(length2) == null) {
                    AbstractC93734aB.A1Z("length", jSONObject2);
                } else {
                    jSONObject2.put("length", length2);
                }
            } catch (JSONException unused3) {
            }
            try {
                if (numValueOf == null) {
                    AbstractC93734aB.A1Z("offset", jSONObject2);
                } else {
                    jSONObject2.put("offset", length);
                }
            } catch (JSONException unused4) {
            }
            String str3 = notePromptResponse.A04;
            int length3 = str3 != null ? str3.length() : 0;
            int i2 = length + length2;
            JSONObject jSONObject3 = new JSONObject();
            Integer numValueOf2 = Integer.valueOf(length3);
            try {
                if (numValueOf2 == null) {
                    AbstractC93734aB.A1Z("length", jSONObject3);
                } else {
                    jSONObject3.put("length", numValueOf2.intValue());
                }
            } catch (JSONException unused5) {
            }
            try {
                if (Integer.valueOf(i2) == null) {
                    AbstractC93734aB.A1Z("offset", jSONObject3);
                } else {
                    jSONObject3.put("offset", i2);
                }
            } catch (JSONException unused6) {
            }
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put(AbstractC93724aA.A00(446), jSONObject2);
            } catch (JSONException unused7) {
            }
            try {
                jSONObject4.put(AbstractC93724aA.A00(448), jSONObject);
            } catch (JSONException unused8) {
            }
            try {
                jSONObject4.put(AbstractC93724aA.A00(447), jSONObject3);
            } catch (JSONException unused9) {
            }
            EZQ ezq = new EZQ();
            ezq.A07("expiration_timestamp_ms", Long.valueOf(notePrompt.A02 * 1000));
            C17700kr c17700kr = C17700kr.A00;
            C24750yX.A0G(c17700kr, 0);
            ezq.A06("mentions", c17700kr);
            ezq.A03(EnumC170697y2.REPLY, "message_type");
            lValueOf = Long.valueOf(notePromptResponse.A01);
            ezq.A07("note_id_corrected", lValueOf);
            ezq.A05("note_type", Integer.valueOf(NoteTypeEnum.A07.value));
            ezq.A03(EnumC25994CMo.PROMPT_RESPONSE, "note_model_type");
            try {
                ezq.A00.put("prompt_info", jSONObject4);
            } catch (JSONException unused10) {
            }
            C190878yk c190878yk = new C190878yk(ezq.A00);
            C5QF c5qf = new C5QF(message);
            c5qf.A0V = this.A03.A03;
            c5qf.A0v = new NoteMetadata(c190878yk);
            messageA0g = AbstractC93734aB.A0g(c5qf);
            strA0o = AbstractC10760Rg.A0o(str2, name.A00(), str3, '\n', '\n');
            i = 28;
        } else {
            C273418w.A0G(this.A01);
            strA0o = null;
            if (C35791gc.A04(fbUserSession)) {
                int iA00 = A00(message, this);
                BRQ brq = this.A03;
                C2KN c2knA05 = AbstractC22354AkF.A05(brq.A09 ? 1 : 0);
                ((C81433qH) C1C7.A02(null, fbUserSession, 83211)).A0I(null, iA00);
                C145146q2 c145146q2 = (C145146q2) C1C7.A02(null, fbUserSession, 67411);
                ThreadSummary threadSummary = (ThreadSummary) brq.A07.getValue();
                EnumC131656Hr enumC131656Hr = brq.A01;
                C27186CqH c27186CqH = this.A09;
                if (c27186CqH != null) {
                    bool = c27186CqH.A00;
                    c27186CqH.A00 = null;
                } else {
                    bool = null;
                }
                c145146q2.A03(enumC131656Hr, c2knA05, threadKey, threadSummary, navigationTrigger, bool, iA00);
                Note note = this.A07;
                if (note != null) {
                    NoteTypeEnum noteTypeEnum = note.A0C;
                    if (noteTypeEnum == NoteTypeEnum.A02 || AbstractC56632gB.A00(noteTypeEnum)) {
                        List<NoteMentionEntry> list = note.A0N;
                        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                        for (NoteMentionEntry noteMentionEntry : list) {
                            JSONObject jSONObject5 = new JSONObject();
                            int i3 = (int) noteMentionEntry.A00;
                            if (Integer.valueOf(i3) == null) {
                                try {
                                    AbstractC93734aB.A1Z("length", jSONObject5);
                                } catch (JSONException unused11) {
                                }
                            } else {
                                jSONObject5.put("length", i3);
                            }
                            int i4 = (int) noteMentionEntry.A01;
                            if (Integer.valueOf(i4) == null) {
                                try {
                                    AbstractC93734aB.A1Z("offset", jSONObject5);
                                } catch (JSONException unused12) {
                                }
                            } else {
                                jSONObject5.put("offset", i4);
                            }
                            arrayListA1R.add(new C23385B6g(jSONObject5));
                        }
                        EZQ ezq2 = new EZQ();
                        ezq2.A07("expiration_timestamp_ms", Long.valueOf(note.A04));
                        ezq2.A06("mentions", arrayListA1R);
                        ezq2.A03(EnumC170697y2.REPLY, "message_type");
                        ezq2.A05("note_type", Integer.valueOf(noteTypeEnum.value));
                        C5QF c5qf2 = new C5QF(message);
                        c5qf2.A0v = new NoteMetadata(new C190878yk(ezq2.A00));
                        messageA0g = AbstractC93734aB.A0g(c5qf2);
                    } else {
                        messageA0g = message;
                    }
                    lValueOf = Long.valueOf(note.A05);
                } else {
                    messageA0g = message;
                    lValueOf = null;
                }
                i = 7;
            } else {
                i = 0;
                messageA0g = message;
                lValueOf = null;
            }
        }
        C5QQ c5qq = (C5QQ) C1C7.A05(fbUserSession, 49653);
        C5QF c5qf3 = new C5QF(messageA0g);
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            c5qf3.A1Q = Integer.valueOf(i);
            C8WK c8wk = new C8WK();
            c8wk.A09 = String.valueOf(jLongValue);
            c8wk.A0E = strA0o;
            c8wk.A0B = "";
            c8wk.A03 = C2A9.A0N;
            c5qf3.A0G = new MessageRepliedTo(c8wk);
        }
        C273418w.A0J(this.A02, new C28533DcN(message, this, 29), c5qq.A0O(AbstractC27681Czq.A00(str), AbstractC93734aB.A0g(c5qf3), navigationTrigger, this.A05));
    }
}
