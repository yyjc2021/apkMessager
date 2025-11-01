package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.mqtt.request.MqttRetriableRequestHandler;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gz5 implements HQL {
    public C35806H2w A00;
    public C35837H4b A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ CreateCustomizableGroupParams A03;
    public final /* synthetic */ MqttRetriableRequestHandler.Deserializer A04;
    public final /* synthetic */ C35214Gmz A05;

    public Gz5(FbUserSession fbUserSession, CreateCustomizableGroupParams createCustomizableGroupParams, MqttRetriableRequestHandler.Deserializer deserializer, C35214Gmz c35214Gmz) {
        this.A05 = c35214Gmz;
        this.A04 = deserializer;
        this.A03 = createCustomizableGroupParams;
        this.A02 = fbUserSession;
    }

    @Override // p000X.HQL
    public boolean BXD() {
        return this.A01.requestId.longValue() == this.A03.A00;
    }

    @Override // p000X.HQL
    public /* bridge */ /* synthetic */ Object CjO() {
        String simpleName;
        String str;
        try {
            C35214Gmz c35214Gmz = this.A05;
            C35806H2w c35806H2w = this.A00;
            FbUserSession fbUserSession = this.A02;
            if (C0DB.A00(c35806H2w.blockedParticiants)) {
                List list = c35806H2w.blockedParticiants;
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    builder.add((Object) ((C48332Ba) C1C7.A03(c35214Gmz.A06, fbUserSession, 65744)).A00(UserKey.A00(((H5H) it.next()).fbid)));
                }
                return new F0d(null, builder.build(), "Either the sender or the receiver blocked the other user, message cannot be sent.", 1545041, false, false);
            }
            String str2 = c35806H2w.threadInfo;
            if (str2 == null) {
                Integer num = c35806H2w.errorCode;
                int iIntValue = num != null ? num.intValue() : EnumC32527FOd.A0G.errorCode;
                Boolean bool = c35806H2w.isRetryable;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                String str3 = c35806H2w.errorMessage;
                return new F0d(null, null, str3 != null ? str3 : null, iIntValue, false, zBooleanValue);
            }
            Long l = c35806H2w.threadId;
            C30646EZg c30646EZg = new C30646EZg();
            C58462jc c58462jc = (C58462jc) C58482jf.A03(c30646EZg.A07).deserializeFromJson(C18M.A00(142), c30646EZg.A03, C58462jc.class, -384400527, str2);
            Preconditions.checkNotNull(c58462jc);
            C58462jc c58462jcA0K = C18N.A0K(C18N.A0K(c58462jc, -1956999195, -1079237672), -874443254, 1517090099);
            Preconditions.checkNotNull(c58462jcA0K);
            EZL ezl = c35214Gmz.A08;
            ThreadCriteria.A02.A00(ThreadKey.A0A(l.longValue()));
            return new F0d(ezl.A0B(ImmutableList.m411of((Object) c58462jcA0K)), null, null, EnumC32527FOd.A0G.errorCode, true, true);
        } catch (C79393mV e) {
            e = e;
            simpleName = C35214Gmz.class.getSimpleName();
            str = "Failed to convert GroupCreationMutationResponse JSON to ThreadQuery format";
            C09E c09eA01 = C09D.A01(simpleName, str);
            c09eA01.A04 = e;
            C18N.A0I(this.A05.A02).DBH(new C09D(c09eA01));
            return new F0d(null, null, e.toString(), 0, false, false);
        } catch (Exception e2) {
            e = e2;
            simpleName = C35214Gmz.class.getSimpleName();
            str = "Failed to parse GroupCreationMutationResponse JSON into ThreadInfo";
            C09E c09eA012 = C09D.A01(simpleName, str);
            c09eA012.A04 = e;
            C18N.A0I(this.A05.A02).DBH(new C09D(c09eA012));
            return new F0d(null, null, e.toString(), 0, false, false);
        }
    }

    @Override // p000X.HQL
    public void D2d(byte[] bArr) {
        try {
            C35837H4b c35837H4bA00 = C35837H4b.A00(AbstractC30253EFc.A08(bArr));
            this.A01 = c35837H4bA00;
            C58952lF c58952lF = new C58952lF();
            byte[] bArr2 = c35837H4bA00.payload;
            C58982lI c58982lI = C58972lH.A02;
            AbstractC30253EFc abstractC30253EFcA0N = AbstractC93764aE.A0N(c58952lF, bArr2, 0, bArr2.length);
            abstractC30253EFcA0N.A0o();
            HashMap mapA1I = null;
            Long lA0C = null;
            ArrayList arrayListA1F = null;
            String strA0l = null;
            Boolean boolA09 = null;
            Integer numA0B = null;
            String strA0l2 = null;
            while (true) {
                C58942lE c58942lEA0h = abstractC30253EFcA0N.A0h();
                byte b = c58942lEA0h.A00;
                if (b == 0) {
                    abstractC30253EFcA0N.A0p();
                    C35806H2w c35806H2w = new C35806H2w();
                    c35806H2w.threadId = lA0C;
                    c35806H2w.blockedParticiants = arrayListA1F;
                    c35806H2w.threadInfo = strA0l;
                    c35806H2w.isRetryable = boolA09;
                    c35806H2w.errorCode = numA0B;
                    c35806H2w.errorMessage = strA0l2;
                    c35806H2w.extra = mapA1I;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A00 = c35806H2w;
                    return;
                }
                short s = c58942lEA0h.A03;
                int i = 0;
                if (s != 99) {
                    switch (s) {
                        case 1:
                            if (b != 10) {
                                TIF.A00(abstractC30253EFcA0N, b);
                                break;
                            } else {
                                lA0C = AbstractC30253EFc.A0C(abstractC30253EFcA0N);
                                break;
                            }
                        case 2:
                            if (b != 15) {
                                TIF.A00(abstractC30253EFcA0N, b);
                                break;
                            } else {
                                int iA07 = AbstractC30253EFc.A07(abstractC30253EFcA0N);
                                arrayListA1F = ECK.A1F(iA07);
                                if (iA07 >= 0) {
                                    while (i < iA07) {
                                        arrayListA1F.add(H5H.A00(abstractC30253EFcA0N));
                                        i++;
                                    }
                                    break;
                                } else {
                                    AbstractC30253EFc.A0D();
                                    break;
                                }
                            }
                        case 3:
                            if (b != 11) {
                                TIF.A00(abstractC30253EFcA0N, b);
                                break;
                            } else {
                                strA0l = abstractC30253EFcA0N.A0l();
                                break;
                            }
                        case 4:
                            if (b != 2) {
                                TIF.A00(abstractC30253EFcA0N, b);
                                break;
                            } else {
                                boolA09 = AbstractC30253EFc.A09(abstractC30253EFcA0N);
                                break;
                            }
                        case 5:
                            if (b != 8) {
                                TIF.A00(abstractC30253EFcA0N, b);
                                break;
                            } else {
                                numA0B = AbstractC30253EFc.A0B(abstractC30253EFcA0N);
                                break;
                            }
                        case 6:
                            if (b != 11) {
                                TIF.A00(abstractC30253EFcA0N, b);
                                break;
                            } else {
                                strA0l2 = abstractC30253EFcA0N.A0l();
                                break;
                            }
                        default:
                            TIF.A00(abstractC30253EFcA0N, b);
                            break;
                    }
                } else if (b == 13) {
                    int iA06 = AbstractC30253EFc.A06(abstractC30253EFcA0N);
                    mapA1I = ECK.A1I(iA06);
                    if (iA06 < 0) {
                        AbstractC30253EFc.A0E();
                    } else {
                        while (i < iA06) {
                            AbstractC30253EFc.A0M(abstractC30253EFcA0N, mapA1I);
                            i++;
                        }
                    }
                } else {
                    TIF.A00(abstractC30253EFcA0N, b);
                }
            }
            throw C0RU.createAndThrow();
        } catch (C79233mE e) {
            C09E c09eA01 = C09D.A01(C35214Gmz.class.getSimpleName(), "Failed to read CreateGroupResponse");
            c09eA01.A04 = e;
            C18N.A0I(this.A05.A02).DBH(new C09D(c09eA01));
        }
    }
}
