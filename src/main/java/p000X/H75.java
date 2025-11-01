package p000X;

import com.facebook.contacts.server.FetchContactsResult;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.threads.ThreadConnectivityContextParam;
import com.facebook.user.model.User;
import com.facebook.user.model.UserIdentifier;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

/* loaded from: classes7.dex */
public final class H75 implements Function {

    /* renamed from: $t */
    public final int f2021$t;

    public H75(int i) {
        this.f2021$t = i;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        String strA0r;
        switch (this.f2021$t) {
            case 0:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult != null) {
                    return ((FetchContactsResult) operationResult.A09()).A01;
                }
                return null;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null) {
                    return ImmutableList.m410of();
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                for (Object obj2 : abstractC1519679d.A00()) {
                    if (obj2 != null) {
                        builder.add(obj2);
                    }
                }
                return builder.build();
            case 2:
                return AnonymousClass001.A0K();
            case 3:
                return ((C4LD) obj).A04;
            case 4:
                return ((User) obj).A0n;
            case 5:
                return ((C58462jc) obj).A0y();
            case 6:
                return ((HT4) obj).A0L(-1475389407, C58462jc.class, 1109187002);
            case 7:
                return ((HT4) obj).A0m();
            case 8:
                return ((User) obj).A17;
            case 9:
                return ((User) obj).A0l;
            case 10:
                UserIdentifier userIdentifier = (UserIdentifier) obj;
                if (userIdentifier != null) {
                    return userIdentifier.getId();
                }
                return null;
            case 11:
                return Integer.valueOf(((EnumC32503FMv) obj).dbValue);
            case 12:
                return ECH.A0M((String) obj);
            case 13:
                List list = (List) ((ImmutableCollection) obj).stream().sorted(new C36129HFt(6)).collect(Collectors.toList());
                list.size();
                return list;
            case 14:
                HT4 ht4 = (HT4) obj;
                if (ht4 == null || (strA0r = ht4.A0r()) == null) {
                    return null;
                }
                HashSet hashSetA0x = AnonymousClass001.A0x();
                String strA0v = ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLThreadConnectivityStatusSubtitleParamIdentifier", -1618432855);
                return new ThreadConnectivityContextParam(strA0v, strA0r, ECJ.A0m(strA0v, "type", hashSetA0x, hashSetA0x));
            case 15:
                ImmutableList.Builder builder2 = ImmutableList.builder();
                C4GG it = ((ImmutableCollection) obj).iterator();
                while (it.hasNext()) {
                    byte[] bArr = (byte[]) it.next();
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    Integer num = C0RG.A00;
                    HashSet hashSetA0m = ECJ.A0m(num, "deviceEndpointType", hashSetA0x2, hashSetA0x2);
                    String strA00 = AbstractC33410FpB.A00(bArr);
                    C2N6.A07(strA00, "publicIdentityKey");
                    builder2.add((Object) new C34220GDd(num, null, null, strA00, hashSetA0m, false));
                }
                return builder2.build();
            case 16:
                return ((OperationResult) obj).A09();
            default:
                return null;
        }
    }
}
