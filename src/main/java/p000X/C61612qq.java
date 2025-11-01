package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;

/* renamed from: X.2qq */
/* loaded from: classes2.dex */
public final class C61612qq extends C4MP {

    /* renamed from: $t */
    public final int f92$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61612qq(C45U c45u, int i) {
        super(c45u);
        this.f92$t = i;
    }

    public C103984td A00(FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            return new C103984td((Supplier) C1C7.A04(fbUserSession, 49192), "contacts_db_properties");
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C1I4 A01(Context context, C4EH c4eh) {
        AbstractC272018e.A0F(this);
        try {
            return new C1I4(context, c4eh);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C40311pR A02(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        AbstractC272018e.A0F(this);
        try {
            return new C40311pR(context, fbUserSession, threadKey);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C37061is A03(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            return new C37061is(fbUserSession, context);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C22798Arq A04(Context context, FbUserSession fbUserSession, E8C e8c, E8D e8d, ImmutableList immutableList, int i, boolean z) {
        AbstractC272018e.A0F(this);
        try {
            return new C22798Arq(context, fbUserSession, e8c, e8d, immutableList, i, z);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C5JF A05(Context context, C4G1 c4g1, EnumC32161Yh enumC32161Yh, C32171Yi c32171Yi) {
        AbstractC272018e.A0F(this);
        try {
            return new C5JF(context, c4g1, enumC32161Yh, c32171Yi);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C30471Nz A06(String str) {
        AbstractC272018e.A0F(this);
        try {
            return new C30471Nz(str);
        } finally {
            AbstractC272018e.A0D();
        }
    }
}
