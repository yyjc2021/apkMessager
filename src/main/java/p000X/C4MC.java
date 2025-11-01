package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.analytics2.healthcounter.HCLogDataStruct;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.falco.fabric.FFSingletonJNILogger;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.facebook.messaging.typingindicator.plugins.metadataloader.inbox.TypingIndicatorMetadataLoader;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.rsys.state.gen.State;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.4MC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4MC extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f343$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C4MC(Object obj, int i) {
        super(1);
        this.f343$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        ECS ecs;
        int i;
        String strA0f;
        int i2;
        Object[] objArrA1a;
        int i3;
        State stateA00;
        switch (this.f343$t) {
            case 0:
                C24750yX.A0G(obj, 0);
                HCLogDataStruct hCLogDataStruct = (HCLogDataStruct) obj;
                InterfaceC93304Yq interfaceC93304Yq = C77273iM.A04;
                if (interfaceC93304Yq != null) {
                    interfaceC93304Yq.DLE();
                    FFSingletonJNILogger.bumpHealthCountersWithDebugInfo(hCLogDataStruct.identitiesDescriptor, hCLogDataStruct.key, hCLogDataStruct.eventName, hCLogDataStruct.traceId, hCLogDataStruct.debugData, hCLogDataStruct.value);
                    break;
                } else {
                    C24750yX.A0O("writeLatch");
                    throw C0RU.createAndThrow();
                }
            case 1:
                Map map = (Map) obj;
                C24750yX.A0G(map, 0);
                map.put("phase", "runEffect");
                map.put(C18M.A00(2045), C3DQ.A00((InterfaceC877046k) this.A00));
                break;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null && (ecs = (ECS) mailboxNullable.value) != null && ecs.mResultSet.getCount() > 0) {
                    C81143pl c81143pl = (C81143pl) this.A00;
                    String str = ((FbUserSessionImpl) c81143pl.A02).A00;
                    Context context = c81143pl.A01;
                    long j = ecs.mResultSet.getLong(0, 0);
                    Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 8);
                    Long nullableLong = ecs.mResultSet.getNullableLong(0, 2);
                    Long nullableLong2 = ecs.mResultSet.getNullableLong(0, 6);
                    String string = ecs.mResultSet.getString(0, 4);
                    int integer = ecs.mResultSet.getInteger(0, 3);
                    Long nullableLong3 = ecs.mResultSet.getNullableLong(0, 5);
                    EnumC122765qD[] enumC122765qDArrValues = EnumC122765qD.values();
                    int length = enumC122765qDArrValues.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 < length) {
                            EnumC122765qD enumC122765qD = enumC122765qDArrValues[i4];
                            if (!C24750yX.areEqual(enumC122765qD.intValue, nullableInteger)) {
                                i4++;
                            } else if (nullableLong != null && string != null) {
                                String strValueOf = String.valueOf(j);
                                EnumC122785qF enumC122785qF = EnumC122785qF.A04;
                                int iOrdinal = enumC122765qD.ordinal();
                                if (iOrdinal == 0 || iOrdinal == 2) {
                                    i = 2132024508;
                                } else if (iOrdinal == 1 || iOrdinal == 3) {
                                    i = 2132024510;
                                } else {
                                    if (iOrdinal != 4) {
                                        throw new C0zg();
                                    }
                                    i = 2132024509;
                                }
                                String strA0t = C18N.A0t(context, i);
                                if (iOrdinal == 0) {
                                    strA0f = C18O.A0f(context, string, 2132033178);
                                    C24750yX.A0C(strA0f);
                                } else {
                                    if (iOrdinal != 2) {
                                        if (iOrdinal != 1) {
                                            if (iOrdinal != 3 && iOrdinal != 4) {
                                                throw new C0zg();
                                            }
                                        }
                                        strA0f = C18O.A0f(context, string, 2132033178);
                                        C24750yX.A0C(strA0f);
                                    }
                                    if (integer == 2) {
                                        i2 = 2132033177;
                                        objArrA1a = new Object[]{string};
                                    } else {
                                        i2 = 2132028797;
                                        objArrA1a = AnonymousClass001.A1a(string, integer - 1);
                                    }
                                    strA0f = context.getString(i2, objArrA1a);
                                    C24750yX.A0F(strA0f);
                                }
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                long micros = timeUnit.toMicros(nullableLong.longValue());
                                long micros2 = nullableLong3 != null ? timeUnit.toMicros(nullableLong3.longValue()) : 0L;
                                long micros3 = nullableLong2 != null ? timeUnit.toMicros(nullableLong2.longValue()) : 0L;
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("{\"security_alert_type\":");
                                sbA0k.append(nullableInteger);
                                sbA0k.append('}');
                                return new C5qI(enumC122785qF, C0RG.A00, strValueOf, "", AbstractC93724aA.A00(179), strA0t, strA0f, "", null, str, null, sbA0k.toString(), micros, micros2, micros3);
                            }
                        }
                    }
                }
                return null;
            case 3:
                C189608wU c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C02M.A05("SubscriptionInitializerV3.selectModel", 883611661);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectModel", -437738944);
                    try {
                        C06A c06a = c189608wU.A04;
                        c06a.put(C4QK.class, null);
                        C02M.A00(1609286621);
                        C02M.A00(2017538014);
                        C02M.A05("SubscriptionInitializerV3.selectModel", 842781659);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectModel", 222814950);
                            try {
                                c06a.put(State.class, null);
                                C02M.A00(-514169784);
                                C02M.A00(1486029032);
                                C191128zA c191128zA = new C191128zA(((InCallActivity) this.A00).A0Y, 0);
                                if (c189608wU.A00 != null) {
                                    throw AnonymousClass001.A0P(AbstractC165597oP.A00(140));
                                }
                                c189608wU.A00 = c191128zA;
                                break;
                            } catch (Throwable th) {
                                C02M.A00(-1894081016);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i3 = 243567428;
                            C02M.A00(i3);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        C02M.A00(224744112);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i3 = 1432511107;
                }
            case 4:
                C80023nd c80023nd = (C80023nd) obj;
                C24750yX.A0G(c80023nd, 0);
                AbstractC186988qx abstractC186988qx = c80023nd.A00;
                if (abstractC186988qx != null && (stateA00 = C8QV.A00(abstractC186988qx)) != null && stateA00.callState != 0) {
                    Function0 function0 = ((InCallActivity) this.A00).A09;
                    if (function0 != null) {
                        function0.invoke();
                        break;
                    }
                } else {
                    C4QK c4qk = (C4QK) c80023nd.A00(C4QK.class);
                    if (c4qk != null) {
                        C78353kW c78353kW = C78343kV.A03;
                        c78353kW.A05("InCallActivity", AnonymousClass001.A0Z(c4qk, "Local call ID change received: ", AnonymousClass001.A0k()), new Object[0]);
                        InCallActivity inCallActivity = (InCallActivity) this.A00;
                        B6B b6b = inCallActivity.A07;
                        if (b6b != null) {
                            if (C24750yX.areEqual(((C8G2) b6b).A11.getValue(), c4qk.A01)) {
                                Intent intent = inCallActivity.getIntent();
                                String str2 = c4qk.A00;
                                intent.putExtra("LOCAL_CALL_ID", str2);
                                InCallActivity.A1D(inCallActivity.getIntent(), inCallActivity, b6b, str2);
                                break;
                            }
                        } else {
                            c78353kW.A06("InCallActivity", "CallScreen == null. Updating local call ID in Intent.", new Object[0]);
                            inCallActivity.getIntent().putExtra("LOCAL_CALL_ID", c4qk.A00);
                            break;
                        }
                    }
                }
                break;
            case 5:
                FbUserSession fbUserSession = ((C77133i5) this.A00).A00;
                View viewA00 = ((C4b5) obj).A00();
                C272118f.A01(66946);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(viewA00);
                if (C18N.A1X(C1CO.A05(fbUserSession), 72339631655487765L)) {
                    boolean z = C18N.A08(C1CO.A03(), 72622962058200287L) == 1;
                    String strA00 = C18M.A00(569);
                    QrCodeFragment qrCodeFragment = new QrCodeFragment();
                    qrCodeFragment.A04 = strA00;
                    qrCodeFragment.A02 = C6HV.A0l;
                    qrCodeFragment.A05 = z;
                    interfaceC875145mA00.DA5(qrCodeFragment, AbstractC22351AkC.A00(386));
                    break;
                }
            case 6:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                ((TypingIndicatorMetadataLoader) this.A00).A05.CFT("TypingIndicator", list);
                break;
            default:
                ((C82473s9) this.A00).A00.A00(new C4b5());
                break;
        }
        return C0Es.A00;
    }
}
