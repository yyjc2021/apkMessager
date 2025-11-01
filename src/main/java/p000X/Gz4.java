package p000X;

import com.facebook.messaging.mqtt.request.MqttRetriableRequestHandler;
import com.facebook.messaging.service.model.AddMembersParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.user.model.UserFbidIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gz4 implements HQL {
    public C35791H2h A00;
    public C35837H4b A01;
    public final /* synthetic */ MqttRetriableRequestHandler.Deserializer A02;
    public final /* synthetic */ Gn0 A03;
    public final /* synthetic */ AddMembersParams A04;

    public Gz4(MqttRetriableRequestHandler.Deserializer deserializer, Gn0 gn0, AddMembersParams addMembersParams) {
        this.A03 = gn0;
        this.A02 = deserializer;
        this.A04 = addMembersParams;
    }

    @Override // p000X.HQL
    public boolean BXD() {
        return this.A01.requestId.longValue() == this.A04.A00.A04;
    }

    @Override // p000X.HQL
    public /* bridge */ /* synthetic */ Object CjO() {
        int i;
        String str;
        ImmutableList immutableListBuild;
        boolean z;
        C32159F0c c32159F0c;
        C35791H2h c35791H2h = this.A00;
        FetchThreadResult fetchThreadResult = FetchThreadResult.A0C;
        List list = c35791H2h.addedParticipants;
        if (list == null) {
            i = EnumC32527FOd.A0G.errorCode;
            str = "No group participants have been added.";
            immutableListBuild = ImmutableList.m410of();
            z = false;
            AbstractC93754aD.A1M(fetchThreadResult, immutableListBuild);
            c32159F0c = new C32159F0c();
            c32159F0c.A03 = true;
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                builder.add((Object) new UserFbidIdentifier(String.valueOf(((H5H) it.next()).fbid)));
            }
            i = EnumC32527FOd.A0G.errorCode;
            str = "";
            immutableListBuild = builder.build();
            z = true;
            AbstractC93754aD.A1M(fetchThreadResult, immutableListBuild);
            c32159F0c = new C32159F0c();
            c32159F0c.A03 = true;
        }
        ((FZC) c32159F0c).A00 = i;
        c32159F0c.A02 = z;
        ((FZC) c32159F0c).A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32159F0c.A00 = fetchThreadResult;
        c32159F0c.A01 = immutableListBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32159F0c;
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
            Boolean boolA09 = null;
            ArrayList arrayListA1F = null;
            Integer numA0B = null;
            String strA0l = null;
            while (true) {
                C58942lE c58942lEA0h = abstractC30253EFcA0N.A0h();
                byte b = c58942lEA0h.A00;
                if (b == 0) {
                    abstractC30253EFcA0N.A0p();
                    C35791H2h c35791H2h = new C35791H2h();
                    c35791H2h.success = boolA09;
                    c35791H2h.addedParticipants = arrayListA1F;
                    c35791H2h.errorCode = numA0B;
                    c35791H2h.errorMessage = strA0l;
                    c35791H2h.extra = mapA1I;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A00 = c35791H2h;
                    return;
                }
                short s = c58942lEA0h.A03;
                if (s != 1) {
                    int i = 0;
                    if (s != 2) {
                        if (s != 3) {
                            if (s != 4) {
                                if (s == 99 && b == 13) {
                                    int iA06 = AbstractC30253EFc.A06(abstractC30253EFcA0N);
                                    mapA1I = ECK.A1I(iA06);
                                    if (iA06 < 0) {
                                        AbstractC30253EFc.A0E();
                                        break;
                                    } else {
                                        while (i < iA06) {
                                            AbstractC30253EFc.A0M(abstractC30253EFcA0N, mapA1I);
                                            i++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFcA0N, b);
                                }
                            } else if (b == 11) {
                                strA0l = abstractC30253EFcA0N.A0l();
                            } else {
                                TIF.A00(abstractC30253EFcA0N, b);
                            }
                        } else if (b == 8) {
                            numA0B = AbstractC30253EFc.A0B(abstractC30253EFcA0N);
                        } else {
                            TIF.A00(abstractC30253EFcA0N, b);
                        }
                    } else if (b == 15) {
                        int iA07 = AbstractC30253EFc.A07(abstractC30253EFcA0N);
                        arrayListA1F = ECK.A1F(iA07);
                        if (iA07 < 0) {
                            AbstractC30253EFc.A0D();
                            break;
                        } else {
                            while (i < iA07) {
                                arrayListA1F.add(H5H.A00(abstractC30253EFcA0N));
                                i++;
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFcA0N, b);
                    }
                } else if (b == 2) {
                    boolA09 = AbstractC30253EFc.A09(abstractC30253EFcA0N);
                } else {
                    TIF.A00(abstractC30253EFcA0N, b);
                }
            }
            throw C0RU.createAndThrow();
        } catch (C79233mE e) {
            C18960nH.A0J("AddGroupMembersMqttHandlerCallbacks", "Failed to read GroupAddParticipantsResponse", e);
        }
    }
}
