package p000X;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.8pa */
/* loaded from: classes5.dex */
public final class C186188pa extends C4MP {

    /* renamed from: $t */
    public final int f398$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186188pa(C45U c45u, int i) {
        super(c45u);
        this.f398$t = i;
    }

    public C93814aK A00(Context context) {
        AbstractC272018e.A0F(this);
        try {
            return new C93814aK(context);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C40264J7f A01(Context context, InterfaceC44221Kt3 interfaceC44221Kt3, String str) {
        AbstractC272018e.A0F(this);
        try {
            C40264J7f c40264J7f = new C40264J7f();
            c40264J7f.A05 = C271818c.A00(69253);
            c40264J7f.A02 = C271818c.A00(98397);
            c40264J7f.A03 = AbstractC93744aC.A0F();
            c40264J7f.A04 = C271818c.A00(65723);
            c40264J7f.A00 = context;
            c40264J7f.A01 = interfaceC44221Kt3;
            c40264J7f.A06 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40264J7f;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public AC7 A02(Cursor cursor, FbUserSession fbUserSession, String str) {
        AbstractC272018e.A0F(this);
        try {
            AC7 ac7 = new AC7();
            HTL htl = (HTL) AbstractC272018e.A05(412);
            HTL htl2 = (HTL) AbstractC272018e.A05(414);
            HTL htl3 = (HTL) AbstractC272018e.A05(415);
            HTL htl4 = (HTL) AbstractC272018e.A05(413);
            ac7.A00 = cursor;
            ac7.A01 = htl.A0P(cursor, fbUserSession, str);
            ac7.A03 = htl2.A0R(cursor, fbUserSession);
            ac7.A02 = htl4.A0Q(cursor, fbUserSession, "thread_key");
            ac7.A04 = htl3.A0S(cursor, fbUserSession);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ac7;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C100934nW A03(Cursor cursor, FbUserSession fbUserSession, String str) {
        AbstractC272018e.A0F(this);
        try {
            C100934nW c100934nW = new C100934nW();
            HTL htl = (HTL) AbstractC272018e.A05(412);
            HTL htl2 = (HTL) AbstractC272018e.A05(414);
            HTL htl3 = (HTL) AbstractC272018e.A05(413);
            c100934nW.A00 = cursor;
            c100934nW.A01 = htl.A0P(cursor, fbUserSession, str);
            c100934nW.A03 = htl2.A0R(cursor, fbUserSession);
            c100934nW.A02 = htl3.A0Q(cursor, fbUserSession, "thread_key");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c100934nW;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C6W6 A04(Context context, String str) {
        AbstractC272018e.A0F(this);
        try {
            return new C6W6(context, str);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C175498Hd A05(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            return new C175498Hd(fbUserSession, context);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C9WP A06(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        AbstractC272018e.A0F(this);
        try {
            C18P.A1J(context, fbUserSession);
            C9WP c9wp = new C9WP();
            c9wp.A00 = context;
            c9wp.A02 = threadKey;
            c9wp.A01 = fbUserSession;
            c9wp.A04 = new AtomicReference();
            c9wp.A03 = AbstractC93744aC.A10();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c9wp;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C6T5 A07(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            return new C6T5(fbUserSession, context);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C6TE A08(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            return new C6TE(fbUserSession, context);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C6T9 A09(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC165037nE interfaceC165037nE, C6T5 c6t5, InterfaceC163747kx interfaceC163747kx, C6T8 c6t8) {
        AbstractC272018e.A0F(this);
        try {
            return new C6T9(context, fbUserSession, abstractC90674Kz, interfaceC165037nE, c6t5, interfaceC163747kx, c6t8);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0049, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x004d, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C48108Mts A0A(Context context, C0X0 c0x0, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C48108Mts c48108Mts = new C48108Mts();
            c48108Mts.A01 = fbUserSession;
            HTL htl = (HTL) AbstractC272018e.A05(648);
            c48108Mts.A00 = context;
            c48108Mts.A03 = (C32936FfS) C28231Dh.A01(context, 131678);
            AbstractC272018e.A0F(htl);
            MXM mxm = new MXM();
            mxm.A00 = context;
            mxm.A02 = (C46866MTq) AbstractC272018e.A07(context, 131447);
            mxm.A01 = c0x0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c48108Mts.A02 = mxm;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c48108Mts;
        } finally {
        }
    }

    public C126115wb A0B(int i) {
        AbstractC272018e.A0F(this);
        try {
            return new C126115wb(i);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C51q A0C(Activity activity) {
        AbstractC272018e.A0F(this);
        try {
            return new C51q(activity);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C144536oz A0D(FbUserSession fbUserSession, String str) {
        AbstractC272018e.A0F(this);
        try {
            return new C144536oz(fbUserSession, str);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C6BJ A0E(InterfaceC163227k6 interfaceC163227k6) {
        AbstractC272018e.A0F(this);
        try {
            return new C6BJ(interfaceC163227k6);
        } finally {
            AbstractC272018e.A0D();
        }
    }
}
