package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import kotlin.jvm.functions.Function1;

/* renamed from: X.CzK */
/* loaded from: classes6.dex */
public abstract class AbstractC27649CzK {
    public final FbUserSession A00;
    public final C273418w A01 = AbstractC22354AkF.A0P();
    public final CJB A02;
    public final CLO A03;

    public AbstractC27649CzK(FbUserSession fbUserSession, CJB cjb, CLO clo) {
        this.A00 = fbUserSession;
        this.A03 = clo;
        this.A02 = cjb;
    }

    private String A01(Context context) {
        return this instanceof CE9 ? C18N.A0t(context, 2132029249) : this instanceof CE8 ? C18N.A0t(context, 2132029229) : this instanceof CE6 ? C18N.A0t(context, 2132024683) : this instanceof CE5 ? C18N.A0t(context, 2132029207) : this instanceof CE4 ? C18N.A0t(context, 2132024683) : C18N.A0t(context, 2132029458);
    }

    public InterfaceC60214UDw A02(Context context, Function1 function1, Function1 function12) {
        if (this instanceof CE6) {
            return TSj.A02(new BTP(C0RG.A00, A01(context), C29978E3t.A00(function1, this, 47)));
        }
        if (this instanceof CE4) {
            return TSj.A02(new BTP(C0RG.A00, A01(context), C29978E3t.A00(function1, this, 46)));
        }
        return TSj.A02(new BTP(C0RG.A00, A01(context), C29978E3t.A00(function1, this, 48)), new BTP(C0RG.A01, C18N.A0t(context, 2132029418), C29978E3t.A00(function12, this, 49)));
    }

    public AbstractC26053CPw A03() {
        E64 e64;
        float f;
        if (this instanceof CE9) {
            e64 = CO9.A0T;
            f = 1.6846846f;
        } else if (this instanceof CE7) {
            e64 = CO9.A0R;
            f = 1.0505618f;
        } else if (this instanceof CE8) {
            e64 = COA.A0j;
            f = 1.87f;
        } else {
            if (this instanceof CE6) {
                return CAZ.A00(COA.A0f, null);
            }
            if (this instanceof CE5) {
                e64 = CO9.A03;
                f = 1.6106558f;
            } else {
                e64 = CO9.A0e;
                f = 1.6652542f;
            }
        }
        return new CAX(e64, f, true);
    }

    public String A04(Context context) {
        return this instanceof CE9 ? AbstractC165627oS.A14(context, AbstractC22360AkL.A0q(context), 2132029250) : this instanceof CE7 ? C18N.A0t(context, 2132033664) : this instanceof CE8 ? C18N.A0t(context, 2132029230) : this instanceof CE6 ? C18N.A0t(context, 2132024684) : this instanceof CE5 ? C18N.A0t(context, 2132029208) : C18N.A0t(context, 2132021066);
    }

    public String A05(Context context) {
        return this instanceof CE9 ? C18N.A0t(context, 2132029251) : this instanceof CE7 ? C18N.A0t(context, 2132033665) : this instanceof CE8 ? C18N.A0t(context, 2132029231) : this instanceof CE6 ? C18N.A0t(context, 2132024685) : this instanceof CE5 ? C18N.A0t(context, 2132029209) : C18N.A0t(context, 2132021067);
    }

    public boolean A06() {
        return !(this instanceof CE9);
    }

    public boolean A07() {
        if (!(this instanceof CE6) && !(this instanceof CE4)) {
            if (this instanceof CE9) {
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A01);
                FbUserSession fbUserSession = this.A00;
                if (!C18N.A1X(C1CO.A05(fbUserSession), 72340576553145875L) || !C18N.A1X(C1CO.A04(c0m4A0I), 72340576553866776L)) {
                    return false;
                }
                C126815yE c126815yE = (C126815yE) AbstractC29061Hl.A06(fbUserSession, 83208);
                NotesAudienceControlType notesAudienceControlTypeA01 = c126815yE.A01();
                if ((C18N.A1X(C1CO.A04(c0m4A0I), 72340576553932313L) && !C273418w.A0B(c126815yE.A01).BRj(AbstractC22356AkH.A0a(C28061Ce.A01, C126815yE.A04, c126815yE.A00))) || notesAudienceControlTypeA01 == NotesAudienceControlType.A06) {
                    return false;
                }
            } else {
                if (this instanceof CE8) {
                    C273418w.A0G(this.A01);
                    return C35791gc.A03(this.A00);
                }
                if (this instanceof CE7) {
                    C273418w.A0G(this.A01);
                    return C35791gc.A02(this.A00);
                }
            }
        }
        return true;
    }
}
