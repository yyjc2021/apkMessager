package p000X;

import android.content.res.Resources;
import android.util.Pair;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HGO implements Callable {
    public final /* synthetic */ View.OnClickListener A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ SingleTapActionConfig A02;
    public final /* synthetic */ C34686Gde A03;
    public final /* synthetic */ ImmutableList A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ boolean A06;

    public HGO(View.OnClickListener onClickListener, FbUserSession fbUserSession, SingleTapActionConfig singleTapActionConfig, C34686Gde c34686Gde, ImmutableList immutableList, List list, boolean z) {
        this.A03 = c34686Gde;
        this.A05 = list;
        this.A00 = onClickListener;
        this.A01 = fbUserSession;
        this.A06 = z;
        this.A02 = singleTapActionConfig;
        this.A04 = immutableList;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Resources.NotFoundException {
        Set setA0x;
        ImmutableList.Builder builder = ImmutableList.builder();
        List list = this.A05;
        if (C0DB.A00(list)) {
            View.OnClickListener onClickListener = this.A00;
            if (onClickListener != null) {
                C34686Gde c34686Gde = this.A03;
                CallerContext callerContext = C34686Gde.A0B;
                Resources resources = ((C32906FeW) c34686Gde.A08.get()).A00.getResources();
                String string = resources.getString(2132027120);
                String string2 = resources.getString(2132027117);
                C34806Gfd c34806Gfd = new C34806Gfd();
                c34806Gfd.A03 = string;
                c34806Gfd.A02 = null;
                c34806Gfd.A01 = string2;
                c34806Gfd.A00 = onClickListener;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) c34806Gfd);
            }
            C34686Gde c34686Gde2 = this.A03;
            FbUserSession fbUserSession = this.A01;
            CallerContext callerContext2 = C34686Gde.A0B;
            if (C0DB.A01(list)) {
                setA0x = AnonymousClass001.A0x();
            } else {
                HashSet hashSet = new HashSet(list.size());
                HashSet hashSetA0x = AnonymousClass001.A0x();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    UserKey userKeyA0R = ThreadKey.A0R(ECF.A0m(it));
                    Preconditions.checkNotNull(userKeyA0R);
                    User userA00 = ((C8NI) C1C7.A04(fbUserSession, 67903)).A00(userKeyA0R);
                    if (userA00 == null) {
                        hashSetA0x.add(userKeyA0R.f3830id);
                    } else {
                        hashSet.add(userA00);
                    }
                }
                Pair pair = new Pair(hashSet, hashSetA0x);
                Object obj = pair.first;
                setA0x = obj == null ? AnonymousClass001.A0x() : (Set) obj;
                Set set = (Set) pair.second;
                if (C0DB.A00(set)) {
                    HashSet hashSetA0y = C18N.A0y(((C22491AmV) c34686Gde2.A04.get()).A00(fbUserSession, AnonymousClass001.A0v(set)));
                    Preconditions.checkArgument(AnonymousClass001.A1P(hashSetA0y.size(), set.size()), "the graph ql fetch for fbids didn't return the same # of results as passed in");
                    if (C0DB.A00(hashSetA0y)) {
                        setA0x.addAll(hashSetA0y);
                    }
                }
            }
            Iterator it2 = setA0x.iterator();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            AbstractC29311Iu.A04(arrayListA0t, it2);
            Collections.sort(arrayListA0t, new C28908Dij());
            Iterator it3 = arrayListA0t.iterator();
            while (it3.hasNext()) {
                builder.add((Object) ((C32906FeW) c34686Gde2.A08.get()).A00(EnumC32537FOn.A0U, (User) it3.next(), this.A06));
            }
        }
        ImmutableList immutableList = this.A04;
        if (C0DB.A00(immutableList)) {
            ArrayList arrayListA02 = AbstractC29301Ir.A02(immutableList);
            C34686Gde c34686Gde3 = this.A03;
            CallerContext callerContext3 = C34686Gde.A0B;
            C32906FeW c32906FeW = (C32906FeW) c34686Gde3.A08.get();
            FbUserSession fbUserSession2 = this.A01;
            boolean z = this.A06;
            Collections.sort(arrayListA02, new C28908Dij());
            ImmutableList.Builder builder2 = ImmutableList.builder();
            C4GG it4 = ((C34362GJx) c32906FeW.A01.get()).A00(fbUserSession2, arrayListA02).iterator();
            while (it4.hasNext()) {
                FUf fUf = (FUf) it4.next();
                String strA10 = ECI.A10(fUf.A01, "\u2026");
                builder2.add((Object) new C34806Gfd(strA10, strA10));
                C4GG it5 = fUf.A00.iterator();
                while (it5.hasNext()) {
                    builder2.add((Object) c32906FeW.A00(EnumC32537FOn.A0U, C18N.A0Z(it5), z));
                }
            }
            ECG.A1P(builder2, builder);
        }
        return builder.build();
    }
}
