package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.reactions.gen.EmojiReactionsModel;
import com.facebook.rsys.reactions.gen.EmojiReactionsParticipantModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8xs */
/* loaded from: classes5.dex */
public final class C190388xs {
    public InterfaceC22109Afr A00;
    public EmojiReactionsModel A01;
    public String A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C4BO A07;
    public final Function0 A08;

    public C190388xs(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 69339);
        this.A05 = AbstractC165607oQ.A0R(context, fbUserSession);
        this.A06 = AbstractC93734aB.A0W();
        this.A03 = AbstractC93734aB.A0d();
        this.A07 = new C188518uc(this, 6);
        this.A08 = new C187138rF(this, 13);
    }

    @NeverInline
    public static final EmojiReactionsParticipantModel A00(EmojiReactionsModel emojiReactionsModel, String str) {
        Object obj = null;
        ArrayList arrayList = emojiReactionsModel.emojiParticipants;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (C24750yX.areEqual(str, ((EmojiReactionsParticipantModel) next).participantId)) {
                obj = next;
                break;
            }
        }
        return (EmojiReactionsParticipantModel) obj;
    }

    public static final void A01(C190388xs c190388xs, EmojiReactionsParticipantModel emojiReactionsParticipantModel) {
        if (((C189988xC) C273418w.A0D(c190388xs.A04)).A01(AbstractC165637oT.A0k(c190388xs.A05))) {
            long jA00 = (emojiReactionsParticipantModel.emojiExpiryTime * 1000) - C273418w.A00(c190388xs.A03);
            if (jA00 >= 0) {
                InterfaceC22109Afr interfaceC22109Afr = c190388xs.A00;
                if (interfaceC22109Afr != null) {
                    C24750yX.A0B(emojiReactionsParticipantModel.emoji.emojiId);
                    interfaceC22109Afr.AP2();
                }
                C1CI c1ciA07 = C273418w.A07(c190388xs.A06);
                final Function0 function0 = c190388xs.A08;
                c1ciA07.A08(new Runnable(function0) { // from class: X.AQ2
                    public static final String __redex_internal_original_name = "ParticipantEmojiReactionStateController$sam$java_lang_Runnable$0";
                    public final /* synthetic */ Function0 A00;

                    {
                        C24750yX.A0G(function0, 1);
                        this.A00 = function0;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.A00.invoke();
                    }
                }, jA00);
            }
        }
    }

    public final void A02() {
        InterfaceC22109Afr interfaceC22109Afr = this.A00;
        if (interfaceC22109Afr != null) {
            interfaceC22109Afr.BSC();
        }
        this.A02 = null;
        this.A00 = null;
        AbstractC165617oR.A0M(this.A05).A02(this.A07);
    }

    public final void A03(InterfaceC22109Afr interfaceC22109Afr, String str) {
        EmojiReactionsParticipantModel emojiReactionsParticipantModelA00;
        C24750yX.A0I(str, interfaceC22109Afr);
        if (this.A00 == null) {
            AbstractC165617oR.A0M(this.A05).A03(this.A07, C18N.A13(EnumC175668Hv.A0G));
        }
        this.A00 = interfaceC22109Afr;
        this.A02 = str;
        EmojiReactionsModel emojiReactionsModel = (EmojiReactionsModel) AbstractC186988qx.A04(EmojiReactionsModel.CONVERTER, AbstractC165637oT.A0k(this.A05));
        this.A01 = emojiReactionsModel;
        if (emojiReactionsModel == null || (emojiReactionsParticipantModelA00 = A00(emojiReactionsModel, str)) == null) {
            return;
        }
        A01(this, emojiReactionsParticipantModelA00);
    }
}
