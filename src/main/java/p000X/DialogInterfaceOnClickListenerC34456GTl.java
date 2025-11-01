package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import com.facebook.user.model.UserKey;

/* renamed from: X.GTl */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34456GTl implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1763$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public DialogInterfaceOnClickListenerC34456GTl(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f1763$t = i;
        this.A00 = obj6;
        this.A05 = obj2;
        this.A03 = obj4;
        this.A04 = obj3;
        this.A02 = obj;
        this.A01 = obj5;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        C6HV c6hv;
        MessengerStoryCreationLoggerData messengerStoryCreationLoggerData;
        C40974Ja4 c40974Ja4;
        C2KN c2kn;
        C2KO c2koA00;
        C2KS c2ksA01;
        EnumC81693qi enumC81693qi;
        switch (this.f1763$t) {
            case 0:
                GS6 gs6 = (GS6) this.A04;
                Context context = (Context) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                GS6.A02(context, (C0X0) this.A02, fbUserSession, (InterfaceC36337HOm) this.A03, gs6, (ThreadSummary) this.A05, "thread_settings", false);
                return;
            case 1:
                dialogInterface.dismiss();
                ((InterfaceC09350Kg) this.A00).resumeWith(C18N.A0g());
                C41843JqO c41843JqO = (C41843JqO) C273418w.A0D(((JWA) this.A05).A00);
                c6hv = (C6HV) this.A03;
                EnumC39768Iub enumC39768Iub = (EnumC39768Iub) this.A01;
                EnumC39798Iv5 enumC39798Iv5 = (EnumC39798Iv5) this.A02;
                messengerStoryCreationLoggerData = (MessengerStoryCreationLoggerData) this.A04;
                C24750yX.A0G(messengerStoryCreationLoggerData, 3);
                c40974Ja4 = (C40974Ja4) C273418w.A0D(c41843JqO.A00);
                c2kn = C2KN.A0T;
                c2koA00 = C41843JqO.A00(enumC39768Iub);
                c2ksA01 = C41843JqO.A01(enumC39798Iv5);
                enumC81693qi = EnumC81693qi.A0O;
                break;
            case 2:
                dialogInterface.dismiss();
                ((InterfaceC09350Kg) this.A00).resumeWith(true);
                C41843JqO c41843JqO2 = (C41843JqO) C273418w.A0D(((JWA) this.A05).A00);
                c6hv = (C6HV) this.A03;
                EnumC39768Iub enumC39768Iub2 = (EnumC39768Iub) this.A01;
                EnumC39798Iv5 enumC39798Iv52 = (EnumC39798Iv5) this.A02;
                messengerStoryCreationLoggerData = (MessengerStoryCreationLoggerData) this.A04;
                C24750yX.A0G(messengerStoryCreationLoggerData, 3);
                c40974Ja4 = (C40974Ja4) C273418w.A0D(c41843JqO2.A00);
                c2kn = C2KN.A0T;
                c2koA00 = C41843JqO.A00(enumC39768Iub2);
                c2ksA01 = C41843JqO.A01(enumC39798Iv52);
                int iOrdinal = enumC39798Iv52.ordinal();
                if (iOrdinal == 0) {
                    enumC81693qi = EnumC81693qi.A1M;
                    break;
                } else if (iOrdinal == 1) {
                    enumC81693qi = EnumC81693qi.A1x;
                    break;
                } else if (iOrdinal == 2) {
                    enumC81693qi = EnumC81693qi.A0i;
                    break;
                } else {
                    if (iOrdinal != 3) {
                        throw C18N.A16();
                    }
                    enumC81693qi = EnumC81693qi.A18;
                    break;
                }
            case 3:
                Object obj = ((C03G) this.A02).element;
                if (obj == null) {
                    C24750yX.A0O("fragmentManager");
                    throw C0RU.createAndThrow();
                }
                LL8 ll8A00 = AbstractC33110Fk6.A00((C0X0) obj, "remove_member");
                C32843FdA c32843FdA = (C32843FdA) AbstractC165617oR.A0o(this.A03);
                ThreadKey threadKey = (ThreadKey) this.A04;
                UserKey userKey = (UserKey) this.A05;
                C24750yX.A0F(userKey);
                Bundle bundleA00 = c32843FdA.A00(threadKey, userKey, "remove_member");
                Object obj2 = this.A00;
                C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
                ll8A00.A00 = new C30625EYk(obj2, c36624HaZ, 4);
                ll8A00.A1R(bundleA00, AbstractC44953LDy.A00(c36624HaZ), "remove_member");
                return;
            default:
                C49827O0f c49827O0f = (C49827O0f) this.A00;
                String strA0p = AbstractC22356AkH.A0p((EditText) this.A05);
                if (strA0p == null) {
                    strA0p = "";
                }
                C48c c48cEdit = c49827O0f.A00.edit();
                c48cEdit.CkF(c49827O0f.A01.A00(AbstractC44809L6o.A00(279)), strA0p);
                c48cEdit.commitImmediately();
                FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                String strA0p2 = AbstractC22356AkH.A0p((EditText) this.A04);
                if (strA0p2 == null) {
                    strA0p2 = "";
                }
                C48c c48cEdit2 = c49827O0f.A00.edit();
                c48cEdit2.CkF(c49827O0f.A01.A00(AbstractC44809L6o.A00(278)), strA0p2);
                c48cEdit2.commitImmediately();
                C49827O0f.A00((Context) this.A02, fbUserSession2, (C48265MyI) this.A01, c49827O0f);
                return;
        }
        c40974Ja4.A01(enumC81693qi, c2kn, c2koA00, c2ksA01, c6hv, messengerStoryCreationLoggerData);
    }
}
