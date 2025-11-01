package p000X;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.util.Base64;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.encryptedbackups.statemanager.model.AutoRestoreOptOutException;
import com.encryptedbackups.statemanager.model.FetchHSMVirtualDeviceInfoException;
import com.encryptedbackups.statemanager.model.SendRecoveryCodeException;
import com.encryptedbackups.storagemanagers.otc.model.OneTimeCodeDevice;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aibotprofiledata.ThreadSettingsAiBotProfileDataLoader;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUnsendMessageUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequence;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.ChatTemplate;
import com.facebook.messaging.data.communitymessaging.DirectInvitePresetModel;
import com.facebook.messaging.friending.jewel.bottomsheet.JewelFriendRequestActionsBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.memberlist.model.Member;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.cql.dataclasses.ThreadMetadataAdapter;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.aibot.imagine.EditWithAiE2eeAttachment;
import com.facebook.xapp.messaging.aibot.imagine.EditWithAiE2eeParams;
import com.google.common.collect.EmptyImmutableListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ako */
/* loaded from: classes6.dex */
public final class C22388Ako implements MailboxCallback {

    /* renamed from: $t */
    public final int f868$t;
    public final Object A00;

    public C22388Ako(Function1 function1, int i) {
        this.f868$t = i;
        switch (i) {
            case 29:
            case 49:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 73:
            case 78:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 105:
            case 118:
            case 119:
            case 121:
            case 131:
            case 133:
            case 137:
            case 139:
            case 146:
                this.A00 = function1;
                break;
            default:
                this.A00 = function1;
                break;
        }
    }

    public static C22388Ako A00(Object obj, int i) {
        return new C22388Ako(obj, i);
    }

    public static C5TO A01(CQLResultSet cQLResultSet, ECS ecs) {
        String string = cQLResultSet.getString(0, 2);
        boolean z = ecs.mResultSet.getBoolean(0, 17);
        Long nullableLong = ecs.mResultSet.getNullableLong(0, 8);
        String string2 = ecs.mResultSet.getString(0, 9);
        String string3 = ecs.mResultSet.getString(0, 10);
        Long nullableLong2 = ecs.mResultSet.getNullableLong(0, 7);
        String string4 = ecs.mResultSet.getString(0, 11);
        String string5 = ecs.mResultSet.getString(0, 12);
        return new C5TO(AbstractC26579Cg4.A00(ecs.mResultSet.getString(0, 16)), AbstractC33487FqQ.A00(ecs.mResultSet.getString(0, 19)), nullableLong, nullableLong2, ecs.mResultSet.getNullableLong(0, 13), ecs.mResultSet.getNullableLong(0, 14), string, string2, string3, string4, string5, z, ecs.mResultSet.getBoolean(0, 20));
    }

    public static String A02(Integer num, Map map) {
        String str;
        switch (num.intValue()) {
            case 0:
                str = "MCAMailboxEncryptedBackupsManagerAvailableOTCDeviceIDDictKey";
                break;
            case 1:
                str = "MCAMailboxEncryptedBackupsManagerAvailableOTCDeviceManufacturerDictKey";
                break;
            case 2:
                str = "MCAMailboxEncryptedBackupsManagerAvailableOTCDeviceModelDictKey";
                break;
            case 3:
                str = "MCAMailboxEncryptedBackupsManagerAvailableOTCDeviceLastLoginLocationDictKey";
                break;
            default:
                str = "MCAMailboxEncryptedBackupsManagerAvailableOTCDeviceLastLoginDateDictKey";
                break;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:308:0x02e7  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v32, types: [java.lang.Long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(int i, Object obj, Object obj2) {
        Function1 function1;
        Object objValueOf;
        InterfaceC09350Kg interfaceC09350Kg;
        Number number;
        Object objA0q;
        MailboxObservableImpl mailboxObservableImpl;
        Object c25772CCk;
        AbstractC62992t9 abstractC62992t9;
        Object objValueOf2;
        Integer nullableInteger;
        C25724C6v c25724C6v;
        InterfaceC09350Kg interfaceC09350Kg2;
        Boolean nullableBoolean;
        switch (i) {
            case 76:
                A0H(obj2, obj);
                break;
            case 77:
                number = (Number) AbstractC22359AkK.A0z(obj2);
                interfaceC09350Kg = (InterfaceC09350Kg) ((C22388Ako) obj).A00;
                if (number == null) {
                    objA0q = AbstractC93744aC.A0Y(number);
                    interfaceC09350Kg2 = interfaceC09350Kg;
                } else {
                    objA0q = null;
                    interfaceC09350Kg2 = interfaceC09350Kg;
                }
                interfaceC09350Kg2.resumeWith(objA0q);
                break;
            case 78:
                C24750yX.A0F(obj2);
                break;
            case 79:
                CUu cUu = (CUu) obj2;
                ((C08R) ((C22388Ako) obj).A00).invoke(Boolean.valueOf(cUu.A04), Integer.valueOf(cUu.A00.intValue()), Integer.valueOf(cUu.A01.intValue()), Integer.valueOf(cUu.A02.intValue()), Integer.valueOf(cUu.A03.intValue()));
                break;
            case 80:
                boolean zA1U = AnonymousClass001.A1U(obj2);
                InterfaceC36416HRw interfaceC36416HRw = (InterfaceC36416HRw) ((C22388Ako) obj).A00;
                if (zA1U) {
                    interfaceC36416HRw.onSuccess();
                    break;
                } else {
                    interfaceC36416HRw.onError(AnonymousClass001.A0T("Failed to ping sharers"));
                    break;
                }
            case 81:
                ((Mailbox) obj2).addStoredProcedureChangedListener(new C22497Amb(((C22388Ako) obj).A00, 11));
                break;
            case 82:
                C22388Ako c22388Ako = (C22388Ako) obj;
                ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
                if (ecsA0e != null && C18N.A04(ecsA0e) != 0) {
                    InterfaceC09350Kg interfaceC09350Kg3 = (InterfaceC09350Kg) c22388Ako.A00;
                    objA0q = AbstractC22357AkI.A0q(ecsA0e, 0);
                    interfaceC09350Kg2 = interfaceC09350Kg3;
                    interfaceC09350Kg2.resumeWith(objA0q);
                    break;
                } else {
                    ((InterfaceC89104Dm) c22388Ako.A00).ADx(null);
                    break;
                }
                break;
            case 83:
                C22388Ako c22388Ako2 = (C22388Ako) obj;
                CCU ccu = (CCU) ((MailboxNullable) obj2).value;
                if (ccu != null && (function1 = ((CAh) c22388Ako2.A00).A02) != null) {
                    int iA04 = C18N.A04(ccu);
                    objValueOf = AnonymousClass001.A0u(iA04);
                    for (int i2 = 0; i2 < iA04; i2++) {
                        objValueOf.add(new C27249CrN(ccu, i2));
                    }
                    function1.invoke(objValueOf);
                    break;
                }
                break;
            case 84:
            case 88:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
            case 91:
            case 98:
            case 109:
            case 115:
            case 119:
            case 132:
            case 136:
            case 146:
                AbstractC22352AkD.A1V(((C22388Ako) obj).A00, obj2);
                break;
            case 85:
                A0I(obj2, obj);
                break;
            case 86:
                C6FA c6fa = (C6FA) obj2;
                C36401hi c36401hi = (C36401hi) ((C22388Ako) obj).A00;
                c36401hi.A01 = c6fa;
                c6fa.addResultCallback(new ECr(c36401hi, 46));
                break;
            case 87:
                C22388Ako c22388Ako3 = (C22388Ako) obj;
                MailboxNullable mailboxNullable = (MailboxNullable) obj2;
                ECS ecs = mailboxNullable != null ? (ECS) mailboxNullable.value : null;
                InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) c22388Ako3.A00;
                if (interfaceC89104Dm.BV1()) {
                    boolean zBooleanValue = false;
                    if (ecs != null && C18N.A04(ecs) > 0 && (nullableBoolean = ecs.mResultSet.getNullableBoolean(0, 5)) != null) {
                        zBooleanValue = nullableBoolean.booleanValue();
                    }
                    objA0q = Boolean.valueOf(zBooleanValue);
                    interfaceC09350Kg2 = interfaceC89104Dm;
                    interfaceC09350Kg2.resumeWith(objA0q);
                    break;
                }
                break;
            case 89:
                A0G(obj2, obj);
                break;
            case 92:
                C22388Ako c22388Ako4 = (C22388Ako) obj;
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj2);
                if (ecsA0e2 != null) {
                    int iA042 = C18N.A04(ecsA0e2);
                    if (Integer.valueOf(iA042) != null && iA042 == 0) {
                    }
                }
                boolean z = false;
                if (ecsA0e2 != null && ecsA0e2.mResultSet.getInteger(0, 1) == 1) {
                    z = true;
                }
                C6Y c6y = (C6Y) c22388Ako4.A00;
                if (c6y.A03 != z) {
                    c6y.A03 = z;
                    c25724C6v = c6y;
                    c25724C6v.A1d();
                    break;
                }
                break;
            case 93:
                C124645tt c124645tt = (C124645tt) obj2;
                C24750yX.A0G(c124645tt, 0);
                ((C27453CvM) ((C22388Ako) obj).A00).A00(c124645tt.A00);
                break;
            case 94:
            case 96:
            case 97:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 105:
            case 106:
            case 107:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            case 116:
            case 117:
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
            case 122:
            case 123:
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
            case 126:
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
            case 128:
            case 129:
            case 130:
            case 133:
            case 135:
            case 138:
            case 139:
            case 141:
            case 144:
            case 148:
            case 149:
            case 154:
            default:
                A0Y(obj2, obj, i);
                break;
            case 95:
                C22388Ako c22388Ako5 = (C22388Ako) obj;
                C1F6 c1f6 = new C1F6();
                List list = (List) ((MailboxNullable) obj2).value;
                if (list != null) {
                    int size = list.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        if (list.get(i3) != null) {
                            c1f6.A08(C18O.A0c(String.valueOf(list.get(i3))));
                        }
                    }
                }
                abstractC62992t9 = (AbstractC62992t9) c22388Ako5.A00;
                objValueOf2 = c1f6.build();
                abstractC62992t9.set(objValueOf2);
                break;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                A0J(obj2, obj);
                break;
            case 118:
                C22388Ako c22388Ako6 = (C22388Ako) obj;
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj2;
                if (mailboxNullable2 != null && (number = (Number) mailboxNullable2.value) != null) {
                    function1 = (Function1) c22388Ako6.A00;
                    objValueOf = AbstractC93744aC.A0Y(number);
                    function1.invoke(objValueOf);
                    break;
                }
                break;
            case 121:
                function1 = (Function1) ((C22388Ako) obj).A00;
                ECS ecs2 = (ECS) ((MailboxNullable) obj2).value;
                objValueOf = Integer.valueOf(ecs2 != null ? ecs2.mResultSet.getInteger(0, 0) : 0);
                function1.invoke(objValueOf);
                break;
            case 124:
            case 155:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj2;
                interfaceC09350Kg = (InterfaceC09350Kg) ((C22388Ako) obj).A00;
                if (mailboxNullable3 != null) {
                    number = (Number) mailboxNullable3.value;
                    interfaceC09350Kg = interfaceC09350Kg;
                    if (number == null) {
                    }
                    interfaceC09350Kg2.resumeWith(objA0q);
                    break;
                }
                objA0q = null;
                interfaceC09350Kg2 = interfaceC09350Kg;
                interfaceC09350Kg2.resumeWith(objA0q);
                break;
            case 131:
                function1 = (Function1) ((C22388Ako) obj).A00;
                objValueOf = Boolean.valueOf(((CUu) obj2).A04);
                function1.invoke(objValueOf);
                break;
            case 134:
                C22388Ako c22388Ako7 = (C22388Ako) obj;
                ECS ecsA0e3 = AbstractC22352AkD.A0e(obj2);
                if (ecsA0e3 != null) {
                    int iA043 = C18N.A04(ecsA0e3);
                    if (Integer.valueOf(iA043) != null && iA043 == 0) {
                    }
                }
                C25724C6v c25724C6v2 = (C25724C6v) c22388Ako7.A00;
                boolean zA1V = false;
                if (ecsA0e3 != null && (nullableInteger = ecsA0e3.mResultSet.getNullableInteger(0, 0)) != null) {
                    zA1V = AbstractC165627oS.A1V(nullableInteger.intValue());
                }
                c25724C6v2.A07 = zA1V;
                c25724C6v = c25724C6v2;
                c25724C6v.A1d();
                break;
            case 137:
                C22388Ako c22388Ako8 = (C22388Ako) obj;
                MailboxNullable mailboxNullable4 = (MailboxNullable) obj2;
                if (mailboxNullable4 != null) {
                    Function1 function12 = (Function1) c22388Ako8.A00;
                    Number number2 = (Number) mailboxNullable4.value;
                    function1 = function12;
                    if (number2 == null) {
                    }
                    objValueOf = AbstractC93744aC.A0Y(number2);
                    function1.invoke(objValueOf);
                    break;
                }
                break;
            case 140:
                C22388Ako c22388Ako9 = (C22388Ako) obj;
                ECS ecsA0e4 = AbstractC22352AkD.A0e(obj2);
                if (ecsA0e4 != null) {
                    InterfaceC09350Kg interfaceC09350Kg4 = (InterfaceC09350Kg) c22388Ako9.A00;
                    objA0q = ecsA0e4.mResultSet.getString(0, 1);
                    interfaceC09350Kg2 = interfaceC09350Kg4;
                    interfaceC09350Kg2.resumeWith(objA0q);
                    break;
                }
                break;
            case 142:
                CQLResultSet cQLResultSet = (CQLResultSet) obj2;
                mailboxObservableImpl = (MailboxObservableImpl) ((DT2) ((C22388Ako) obj).A00).A03;
                c25772CCk = null;
                if (cQLResultSet != null) {
                    c25772CCk = new CC6(cQLResultSet);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(c25772CCk));
                break;
            case 143:
                CQLResultSet cQLResultSet2 = (CQLResultSet) obj2;
                mailboxObservableImpl = (MailboxObservableImpl) ((DT2) ((C22388Ako) obj).A00).A03;
                c25772CCk = null;
                if (cQLResultSet2 != null) {
                    c25772CCk = new C25783CCv(cQLResultSet2);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(c25772CCk));
                break;
            case 145:
                CQLResultSet cQLResultSet3 = (CQLResultSet) obj2;
                mailboxObservableImpl = (MailboxObservableImpl) ((DT2) ((C22388Ako) obj).A00).A03;
                c25772CCk = null;
                if (cQLResultSet3 != null) {
                    c25772CCk = new CC5(cQLResultSet3);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(c25772CCk));
                break;
            case 147:
                CQLResultSet cQLResultSet4 = (CQLResultSet) obj2;
                mailboxObservableImpl = (MailboxObservableImpl) ((C22570Anp) ((C22388Ako) obj).A00).A02;
                c25772CCk = null;
                if (cQLResultSet4 != null) {
                    c25772CCk = new CCQ(cQLResultSet4);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(c25772CCk));
                break;
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                int i4 = ((C5RU) obj2).A00;
                abstractC62992t9 = (AbstractC62992t9) ((C22388Ako) obj).A00;
                objValueOf2 = Boolean.valueOf(AnonymousClass001.A1O(i4));
                abstractC62992t9.set(objValueOf2);
                break;
            case 151:
                CQLResultSet cQLResultSet5 = (CQLResultSet) obj2;
                mailboxObservableImpl = (MailboxObservableImpl) ((DT2) ((C22388Ako) obj).A00).A03;
                c25772CCk = null;
                if (cQLResultSet5 != null) {
                    c25772CCk = new CCW(cQLResultSet5);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(c25772CCk));
                break;
            case 152:
                CQLResultSet cQLResultSet6 = (CQLResultSet) obj2;
                mailboxObservableImpl = (MailboxObservableImpl) ((DT4) ((C22388Ako) obj).A00).A03;
                c25772CCk = cQLResultSet6 == null ? null : new C25781CCt(cQLResultSet6);
                mailboxObservableImpl.setResult(new MailboxNullable(c25772CCk));
                break;
            case 153:
                CQLResultSet cQLResultSet7 = (CQLResultSet) obj2;
                mailboxObservableImpl = (MailboxObservableImpl) ((DT2) ((C22388Ako) obj).A00).A03;
                c25772CCk = null;
                if (cQLResultSet7 != null) {
                    c25772CCk = new C25772CCk(cQLResultSet7);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(c25772CCk));
                break;
        }
    }

    @NeverInline
    public static void A04(MailboxObservable mailboxObservable, Object obj, int i) {
        mailboxObservable.addResultCallback(new C22388Ako(obj, i));
    }

    @NeverInline
    public static void A05(C4GJ c4gj, Object obj, int i) {
        c4gj.A09(new C22388Ako(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static void A06(Object obj, Object obj2) {
        ?? A1S;
        BT0 bt0;
        C23885BPm c23885BPm;
        C26134CTf c26134CTf = (C26134CTf) obj;
        C25763CCb c25763CCb = c26134CTf.A01;
        CCZ ccz = c26134CTf.A00;
        C25764CCc c25764CCc = c26134CTf.A02;
        C27367CtX c27367CtX = (C27367CtX) ((C22388Ako) obj2).A00;
        if (c25763CCb != null) {
            C066307b c066307bA14 = AbstractC22359AkK.A14(c25763CCb);
            A1S = AnonymousClass177.A1S(c066307bA14);
            Iterator it = c066307bA14.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                String strValueOf = String.valueOf(AbstractC22358AkJ.A0A(c25763CCb, iA03));
                String strA0q = AbstractC22357AkI.A0q(c25763CCb, iA03);
                C24750yX.A0C(strA0q);
                String strValueOf2 = String.valueOf(c25763CCb.mResultSet.getNullableLong(iA03, 11));
                String string = c25763CCb.mResultSet.getString(iA03, 22);
                if (string == null) {
                    string = c25763CCb.mResultSet.getString(iA03, 23);
                }
                String string2 = c25763CCb.mResultSet.getString(iA03, 24);
                String string3 = c25763CCb.mResultSet.getString(iA03, 25);
                Long nullableLong = c25763CCb.mResultSet.getNullableLong(iA03, 26);
                long jA07 = AbstractC22353AkE.A07(c25763CCb, iA03, 10);
                String string4 = c25763CCb.mResultSet.getString(iA03, 19);
                if (string4 == null) {
                    string4 = "";
                }
                int integer = c25763CCb.mResultSet.getInteger(iA03, 7);
                int integer2 = c25763CCb.mResultSet.getInteger(iA03, 6);
                String string5 = c25763CCb.mResultSet.getString(iA03, 17);
                String strA0x = AbstractC22357AkI.A0x(c25763CCb, iA03);
                Long nullableLong2 = c25763CCb.mResultSet.getNullableLong(iA03, 20);
                String string6 = c25763CCb.mResultSet.getString(iA03, 21);
                EmptyImmutableListMultimap emptyImmutableListMultimapA00 = ImmutableListMultimap.A00();
                C23888BPp c23888BPp = new C23888BPp();
                c23888BPp.A07 = strValueOf;
                c23888BPp.A06 = strA0q;
                c23888BPp.A08 = strValueOf2;
                c23888BPp.A0D = string;
                c23888BPp.A0F = string2;
                c23888BPp.A0E = string3;
                c23888BPp.A05 = nullableLong;
                c23888BPp.A02 = jA07;
                c23888BPp.A0A = string4;
                c23888BPp.A00 = integer;
                c23888BPp.A01 = integer2;
                c23888BPp.A0C = strA0x;
                c23888BPp.A0B = string5;
                c23888BPp.A03 = emptyImmutableListMultimapA00;
                c23888BPp.A04 = nullableLong2;
                c23888BPp.A09 = string6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A1S.add(c23888BPp);
            }
        } else {
            A1S = C17700kr.A00;
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) A1S);
        if (ccz == null || C18N.A04(ccz) <= 0) {
            bt0 = new BT0(3, null, false, 8, null);
        } else {
            bt0 = new BT0(ccz.mResultSet.getBoolean(0, 1), AbstractC22357AkI.A0o(ccz, 0), 8);
            c27367CtX.A0A = true;
        }
        if (c25764CCc == null || C18N.A04(c25764CCc) <= 0) {
            c23885BPm = null;
        } else {
            long jA06 = AbstractC22353AkE.A06(c25764CCc);
            String strA0o = AbstractC22357AkI.A0o(c25764CCc, 0);
            C24750yX.A0C(strA0o);
            long j = c25764CCc.mResultSet.getLong(0, 5);
            long j2 = c25764CCc.mResultSet.getLong(0, 7);
            int integer3 = c25764CCc.mResultSet.getInteger(0, 8);
            c23885BPm = new C23885BPm();
            c23885BPm.A04 = strA0o;
            c23885BPm.A02 = j;
            c23885BPm.A03 = j2;
            c23885BPm.A01 = jA06;
            c23885BPm.A00 = integer3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c27367CtX.A06 = bt0;
        BTQ btq = new BTQ(c23885BPm, immutableListCopyOf, !c27367CtX.A0A ? C0RG.A01 : bt0.A01 ? C0RG.A00 : immutableListCopyOf.isEmpty() ? C0RG.A0N : C0RG.A0C);
        MutableLiveData mutableLiveData = c27367CtX.A03;
        if (btq.equals(mutableLiveData.getValue())) {
            return;
        }
        AbstractC22360AkL.A13(mutableLiveData, c27367CtX.A04, btq);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static void A07(Object obj, Object obj2) {
        ?? A1R;
        BT0 bt0;
        CT0 ct0 = (CT0) obj;
        C24750yX.A0G(ct0, 0);
        C25765CCd c25765CCd = ct0.A01;
        C25762CCa c25762CCa = ct0.A00;
        CW8 cw8 = (CW8) ((C22388Ako) obj2).A00;
        if (c25765CCd != null) {
            C066307b c066307bA14 = AbstractC22359AkK.A14(c25765CCd);
            A1R = AnonymousClass177.A1R(c066307bA14);
            Iterator it = c066307bA14.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                long jA07 = AbstractC22353AkE.A07(c25765CCd, iA03, 0);
                String strA0o = AbstractC22357AkI.A0o(c25765CCd, iA03);
                C24750yX.A0C(strA0o);
                long j = c25765CCd.mResultSet.getLong(iA03, 5);
                long j2 = c25765CCd.mResultSet.getLong(iA03, 7);
                int integer = c25765CCd.mResultSet.getInteger(iA03, 8);
                long j3 = c25765CCd.mResultSet.getLong(iA03, 3);
                String strA0v = AbstractC22357AkI.A0v(c25765CCd, iA03);
                if (strA0v == null) {
                    strA0v = "";
                }
                String strA0y = AbstractC22357AkI.A0y(c25765CCd, iA03);
                String str = strA0y != null ? strA0y : "";
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(strA0v);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                List listA0j = AbstractC12100Xa.A0j(AbstractC16250gj.A1H(uriA04, uriA042));
                C23886BPn c23886BPn = new C23886BPn();
                c23886BPn.A06 = listA0j;
                c23886BPn.A05 = strA0o;
                c23886BPn.A02 = j;
                c23886BPn.A03 = j2;
                c23886BPn.A01 = jA07;
                c23886BPn.A00 = integer;
                c23886BPn.A04 = j3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A1R.add(c23886BPn);
            }
        } else {
            A1R = C17700kr.A00;
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) A1R);
        if (c25762CCa == null || C18N.A04(c25762CCa) <= 0) {
            bt0 = new BT0(3, null, false, 9, null);
        } else {
            bt0 = new BT0(c25762CCa.mResultSet.getBoolean(0, 1), AbstractC22357AkI.A0o(c25762CCa, 0), 9);
            cw8.A0C = true;
        }
        cw8.A06 = bt0;
        BTS bts = new BTS(immutableListCopyOf, !cw8.A0C ? C0RG.A01 : immutableListCopyOf.isEmpty() ? C0RG.A0N : bt0.A01 ? C0RG.A00 : C0RG.A0C);
        MutableLiveData mutableLiveData = cw8.A01;
        if (bts.equals(mutableLiveData.getValue())) {
            return;
        }
        AbstractC22360AkL.A13(mutableLiveData, cw8.A02, bts);
    }

    public static void A08(Object obj, Object obj2) {
        C22388Ako c22388Ako = (C22388Ako) obj2;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        if (ecsA0e != null) {
            C23115AxR c23115AxR = (C23115AxR) c22388Ako.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C066307b c066307bA09 = AbstractC066207a.A09(0, C18N.A04(ecsA0e));
            ArrayList arrayListA1S = AnonymousClass177.A1S(c066307bA09);
            Iterator it = c066307bA09.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                String str = "";
                String strA0p = AbstractC22357AkI.A0p(ecsA0e, iA03);
                C2N6.A07(strA0p, "name");
                String strA0v = AbstractC22357AkI.A0v(ecsA0e, iA03);
                if (strA0v == null) {
                    strA0v = "";
                }
                String strA16 = AbstractC93734aB.A16(ecsA0e, iA03, 10);
                if (strA16 == null) {
                    strA16 = "";
                }
                String strA0w = AbstractC22357AkI.A0w(ecsA0e, iA03);
                if (strA0w == null) {
                    strA0w = "";
                }
                long jA0A = AbstractC22358AkJ.A0A(ecsA0e, iA03);
                String strA0q = AbstractC22357AkI.A0q(ecsA0e, iA03);
                if (strA0q == null) {
                    strA0q = "";
                }
                String strA0t = AbstractC22357AkI.A0t(ecsA0e, iA03);
                if (strA0t != null) {
                    str = strA0t;
                }
                long jA0A2 = AbstractC93754aD.A0A(AbstractC22357AkI.A0h(ecsA0e, iA03));
                boolean z = ecsA0e.mResultSet.getBoolean(iA03, 5);
                boolean zA1Y = AbstractC22361AkM.A1Y(ecsA0e.mResultSet, iA03, 6);
                Member member = new Member();
                member.A00 = jA0A;
                C2N6.A07(strA0v, "firstName");
                member.A02 = strA0v;
                member.A08 = z;
                member.A09 = zA1Y;
                C2N6.A07(strA0p, "name");
                member.A03 = strA0p;
                C2N6.A07(strA0w, "nickname");
                member.A04 = strA0w;
                C2N6.A07(strA0q, "profilePictureUrl");
                member.A05 = strA0q;
                member.A01 = jA0A2;
                member.A06 = str;
                C2N6.A07(strA16, "subtitle");
                member.A07 = strA16;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22360AkL.A1T(member, arrayListA0t, arrayListA1S);
            }
            c23115AxR.A02.A00(c23115AxR, arrayListA0t);
        }
    }

    public static void A09(Object obj, Object obj2) {
        ECS ecs;
        C22388Ako c22388Ako = (C22388Ako) obj2;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null || C18N.A04(ecs) <= 0) {
            return;
        }
        Long lA0h = AbstractC22357AkI.A0h(ecs, 0);
        String strA0s = AbstractC22357AkI.A0s(ecs, 0);
        Long nullableLong = ecs.mResultSet.getNullableLong(0, 7);
        int integer = ecs.mResultSet.getInteger(0, 0);
        String strA0n = AbstractC22357AkI.A0n(ecs, 0);
        byte[] blob = ecs.mResultSet.getBlob(0, 2);
        byte[] blob2 = ecs.mResultSet.getBlob(0, 3);
        long j = ecs.mResultSet.getLong(0, 5);
        byte[] blob3 = ecs.mResultSet.getBlob(0, 4);
        if (strA0n == null || blob == null || blob2 == null || blob3 == null) {
            return;
        }
        String strEncodeToString = Base64.encodeToString(blob, 0);
        C24750yX.A0C(strEncodeToString);
        String strA0r = AbstractC93744aC.A0r(strEncodeToString);
        String strEncodeToString2 = Base64.encodeToString(blob2, 0);
        C24750yX.A0C(strEncodeToString2);
        String strA0r2 = AbstractC93744aC.A0r(strEncodeToString2);
        String strEncodeToString3 = Base64.encodeToString(blob3, 0);
        C24750yX.A0C(strEncodeToString3);
        AbstractC22352AkD.A1V(c22388Ako.A00, new EditWithAiE2eeParams(new EditWithAiE2eeAttachment(nullableLong, strA0s, strA0n, strA0r, strA0r2, AbstractC93744aC.A0r(strEncodeToString3), integer, j), lA0h));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0A(Object obj, Object obj2) {
        boolean zEquals;
        short s;
        CKA ckaValueOf;
        String strA0v = AbstractC22356AkH.A0v(obj);
        C27554CxP c27554CxP = (C27554CxP) ((C22388Ako) obj2).A00;
        C27591CyC c27591CyC = c27554CxP.A07;
        switch (strA0v.hashCode()) {
            case -1149187101:
                zEquals = strA0v.equals("SUCCESS");
                s = 2;
                if (!zEquals) {
                    s = 51;
                    break;
                }
                break;
            case -368591510:
                zEquals = strA0v.equals("FAILURE");
                s = 3;
                if (!zEquals) {
                }
                break;
            case 35394935:
                zEquals = strA0v.equals("PENDING");
                s = 48;
                if (!zEquals) {
                }
                break;
            case 1980572282:
                zEquals = strA0v.equals("CANCEL");
                s = 4;
                if (!zEquals) {
                }
                break;
        }
        boolean zEquals2 = strA0v.equals("SUCCESS");
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c27591CyC.A01);
        if (zEquals2) {
            quickPerformanceLoggerA0C.markerPoint(976894884, "verification_success");
        } else {
            quickPerformanceLoggerA0C.markerAnnotate(976894884, "minos_verification_error", 3);
        }
        C273418w.A0C(c27591CyC.A01).markerEnd(976894884, s);
        try {
            ckaValueOf = CKA.valueOf(strA0v);
        } catch (IllegalArgumentException unused) {
            ckaValueOf = CKA.A04;
        }
        c27554CxP.A01(ckaValueOf, CJ0.A02);
    }

    public static void A0B(Object obj, Object obj2) {
        C22388Ako c22388Ako = (C22388Ako) obj2;
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
        if (ecsA0n == null || C18N.A04(ecsA0n) == 0) {
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        int iA04 = C18N.A04(ecsA0n);
        for (int i = 0; i < iA04; i++) {
            long jA07 = AbstractC22353AkE.A07(ecsA0n, i, 0);
            String strA0n = AbstractC22357AkI.A0n(ecsA0n, i);
            C24750yX.A0C(strA0n);
            String strA0o = AbstractC22357AkI.A0o(ecsA0n, i);
            String strA0s = AbstractC22357AkI.A0s(ecsA0n, i);
            if (strA0s == null) {
                strA0s = "";
            }
            Boolean nullableBoolean = ecsA0n.mResultSet.getNullableBoolean(i, 14);
            String strA0z = AbstractC22357AkI.A0z(ecsA0n, i);
            if (strA0z == null) {
                strA0z = "";
            }
            BQI bqi = new BQI();
            bqi.A01 = jA07;
            bqi.A04 = strA0n;
            bqi.A05 = strA0o;
            bqi.A03 = strA0s;
            bqi.A02 = nullableBoolean;
            bqi.A06 = strA0z;
            bqi.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) bqi);
        }
        CXT cxt = (CXT) c22388Ako.A00;
        C273418w.A07(cxt.A02).A06(new RunnableC28753DgE(cxt, builder));
    }

    public static void A0C(Object obj, Object obj2) {
        C27252CrQ c27252CrQ = (C27252CrQ) obj;
        C27314CsU c27314CsU = (C27314CsU) ((C22388Ako) obj2).A00;
        List list = c27252CrQ.A01;
        if (list == null) {
            list = C17700kr.A00;
        }
        List list2 = c27252CrQ.A02;
        if (list2 == null) {
            list2 = C17700kr.A00;
        }
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(116);
        c58472jeA0H.A0B("conversation_text", list);
        c58472jeA0H.A0B("responsible_text", list2);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(c58472jeA0H, "input");
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BLA.class, null, "AutomatedScamReviewQuery", null, "fbandroid", null, -1825254982, 0, 940221412L, 940221412L, false, true));
        String str = c27314CsU.A03;
        String str2 = c27314CsU.A04;
        D4W d4w = c27314CsU.A01;
        C273418w.A0J(d4w.A02, new C28528DcI(c27314CsU.A00, d4w, c27314CsU.A02, str, str2, 1), AbstractC93744aC.A0T(d4w.A01, c84793wtA0F));
    }

    public static void A0D(Object obj, Object obj2) {
        C22388Ako c22388Ako = (C22388Ako) obj2;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        if (ecsA0e != null) {
            C23115AxR c23115AxR = (C23115AxR) c22388Ako.A00;
            if (C18N.A04(ecsA0e) > 0) {
                c23115AxR.A07 = AbstractC22357AkI.A0u(ecsA0e, 0);
                c23115AxR.A09 = ecsA0e.mResultSet.getBoolean(0, 5);
                c23115AxR.A08 = ecsA0e.mResultSet.getBoolean(0, 7);
                C26976Cme c26976Cme = c23115AxR.A05;
                if (c26976Cme != null) {
                    boolean z = c23115AxR.A09;
                    CXU cxu = c26976Cme.A00;
                    AbstractC22357AkI.A0G(cxu.A01).A00((MutableLiveData) cxu.A05.getValue(), Boolean.valueOf(z));
                }
            } else {
                c23115AxR.A07 = "";
                c23115AxR.A08 = true;
                c23115AxR.A09 = false;
                c23115AxR.A02.A00(c23115AxR, C17700kr.A00);
            }
            C23115AxR.A00(c23115AxR.A01, c23115AxR);
        }
    }

    public static void A0E(Object obj, Object obj2) {
        long j;
        CCY ccy;
        C22388Ako c22388Ako = (C22388Ako) obj2;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        try {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (mailboxNullable == null || (ccy = (CCY) mailboxNullable.value) == null) {
                j = 0;
            } else {
                int iA04 = C18N.A04(ccy);
                for (int i = 0; i < iA04; i++) {
                    C18N.A1R(arrayListA0t, ccy.mResultSet.getLong(i, 79));
                }
                j = ccy.mResultSet.getLong(iA04 - 1, 87);
            }
            if (arrayListA0t.isEmpty()) {
                ((SettableFuture) c22388Ako.A00).setException(AnonymousClass001.A0L("No messages found"));
                return;
            }
            SettableFuture settableFuture = (SettableFuture) c22388Ako.A00;
            CSf cSf = new CSf();
            cSf.A01 = arrayListA0t;
            cSf.A00 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            settableFuture.set(cSf);
        } catch (Exception e) {
            ((AbstractC62992t9) c22388Ako.A00).setException(e);
        }
    }

    public static void A0F(Object obj, Object obj2) {
        C22388Ako c22388Ako = (C22388Ako) obj2;
        C02M.A05("UnreadReelsSettingsRepository,observeUnreadReelsSettings.observerCallback", 1561104324);
        ECS ecs = (ECS) ((MailboxNullable) obj).value;
        Integer numValueOf = ecs != null ? Integer.valueOf(C18N.A04(ecs)) : null;
        boolean z = false;
        if ((numValueOf == null || numValueOf.intValue() != 0) && ecs != null && C18O.A1Y(ecs.mResultSet.getNullableBoolean(0, 8), true)) {
            z = true;
        }
        ((C124915uM) c22388Ako.A00).A07.DG3(Boolean.valueOf(z));
        C02M.A00(-357748654);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0G(Object obj, Object obj2) {
        C25784CCw c25784CCw;
        boolean z;
        C77 c77;
        C22388Ako c22388Ako = (C22388Ako) obj2;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        if (mailboxNullable != null) {
            c25784CCw = (C25784CCw) mailboxNullable.value;
            if (c25784CCw != null) {
                c25784CCw.mResultSet.getLong(0, 0);
                ThreadMetadataAdapter threadMetadataAdapter = c25784CCw.A00;
                if (threadMetadataAdapter == null) {
                    threadMetadataAdapter = new ThreadMetadataAdapter();
                    c25784CCw.A00 = threadMetadataAdapter;
                }
                C89174Dt c89174Dt = (C89174Dt) threadMetadataAdapter.getNullableAdaptedObject(0, new C28923Diy(c25784CCw, 7));
                if (c89174Dt != null) {
                    boolean zA0C = c89174Dt.A00.A0C(736036101);
                    z = true;
                    if (!zA0C) {
                    }
                }
            }
            c77 = (C77) c22388Ako.A00;
            c77.A08 = !z;
            AnonymousClass001.A09().post(new RunnableC28614Ddp(c77));
            c77.A05 = c25784CCw != null ? AbstractC165617oR.A0r(AbstractC22358AkJ.A0A(c25784CCw, 0)) : null;
            if (c77.A06) {
                DAO dao = (DAO) C273418w.A0D(c77.A0B);
                if (c77.A01 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                String str = c77.A05;
                ThreadKey threadKey = c77.A02;
                C62112rg c62112rgA01 = DAO.A01(dao);
                if (c62112rgA01.isSampled()) {
                    C62112rg.A07(c62112rgA01, "view_name", 80);
                    c62112rgA01.A0H("action_type");
                    DAO.A03(threadKey != null ? DAO.A00(threadKey) : null, c62112rgA01, threadKey, str);
                    AbstractC22360AkL.A16(c62112rgA01, threadKey != null && threadKey.A15());
                }
                c77.A06 = true;
                return;
            }
            return;
        }
        c25784CCw = null;
        z = false;
        c77 = (C77) c22388Ako.A00;
        c77.A08 = !z;
        AnonymousClass001.A09().post(new RunnableC28614Ddp(c77));
        c77.A05 = c25784CCw != null ? AbstractC165617oR.A0r(AbstractC22358AkJ.A0A(c25784CCw, 0)) : null;
        if (c77.A06) {
        }
    }

    public static void A0H(Object obj, Object obj2) {
        ECS ecs = (ECS) obj;
        CVQ cvq = (CVQ) ((C22388Ako) obj2).A00;
        C26905ClU c26905ClU = cvq.A03;
        if (c26905ClU != null) {
            C24750yX.A0F(ecs);
            C24750yX.A0G(ecs, 0);
            C25719C6q c25719C6q = c26905ClU.A00;
            c25719C6q.A06 = ecs.mResultSet.getBoolean(0, 1);
            c25719C6q.A04 = Integer.valueOf(AbstractC22357AkI.A01(ecs, 0));
            c25719C6q.A05 = ecs.mResultSet.getNullableInteger(0, 4);
            c25719C6q.A03 = ecs.mResultSet.getNullableBoolean(0, 3);
            c25719C6q.A1d();
        }
        Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 4);
        Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(0, 3);
        if (nullableInteger == null && nullableBoolean == null && cvq.A06) {
            AbstractC45281yp.A01(cvq.A04, AbstractC22356AkH.A0Z(cvq.A01));
            cvq.A06 = false;
        }
    }

    public static void A0I(Object obj, Object obj2) {
        C22388Ako c22388Ako = (C22388Ako) obj2;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        Integer numValueOf = ecsA0e != null ? Integer.valueOf(C18N.A04(ecsA0e)) : null;
        boolean z = false;
        if ((numValueOf == null || numValueOf.intValue() != 0) && ecsA0e != null && C18O.A1Y(ecsA0e.mResultSet.getNullableBoolean(0, 5), true)) {
            z = true;
        }
        C25713C6k c25713C6k = (C25713C6k) c22388Ako.A00;
        ((C27141CpX) C273418w.A0D(c25713C6k.A06)).A00 = z;
        c25713C6k.requireActivity().setResult(-1, new Intent().putExtra("IntentMemorySettingsEnabledResultsKey", z));
        if (!z) {
            C25713C6k.A01(c25713C6k, false);
        }
        c25713C6k.A1d();
    }

    public static void A0J(Object obj, Object obj2) {
        Number number = (Number) AbstractC22359AkK.A0z(obj);
        boolean z = false;
        int iA03 = C18P.A03(number);
        B4Y b4y = (B4Y) ((C22388Ako) obj2).A00;
        int i = B4Y.A0O;
        if (C18N.A1X(C273418w.A08(b4y.A0G), 36318990787099470L)) {
            if (b4y.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C273418w c273418w = AbstractC53212Yw.A04;
            if (iA03 < C18N.A08(C1CO.A08(), 36601668346976130L)) {
                z = true;
            }
        }
        b4y.A0E = z;
        b4y.A0C = z;
        B4Y.A01(b4y);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0K(Object obj, Object obj2) {
        Integer num;
        String string;
        C1CQ c1cq;
        C22388Ako c22388Ako = (C22388Ako) obj;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
        if (ecsA0e != null) {
            C23116AxS c23116AxS = (C23116AxS) c22388Ako.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C066307b c066307bA09 = AbstractC066207a.A09(0, C18N.A04(ecsA0e));
            ArrayList arrayListA1S = AnonymousClass177.A1S(c066307bA09);
            Iterator it = c066307bA09.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                long jA07 = AbstractC22353AkE.A07(ecsA0e, iA03, 0);
                long jA0A = AbstractC22358AkJ.A0A(ecsA0e, iA03);
                String strA0o = AbstractC22357AkI.A0o(ecsA0e, iA03);
                C2N6.A07(strA0o, "name");
                String strA0u = AbstractC22357AkI.A0u(ecsA0e, iA03);
                if (strA0u == null) {
                    strA0u = "";
                }
                String string2 = ecsA0e.mResultSet.getString(iA03, 23);
                if (string2 == null) {
                    string2 = "";
                }
                if (!C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136152356076L) || (string = ecsA0e.mResultSet.getString(iA03, 33)) == null) {
                    string = "";
                }
                boolean z = ecsA0e.mResultSet.getBoolean(iA03, 4);
                boolean zA1Y = AbstractC22361AkM.A1Y(ecsA0e.mResultSet, iA03, 13);
                boolean zA1Y2 = AbstractC22361AkM.A1Y(ecsA0e.mResultSet, iA03, 11);
                boolean zA1Y3 = AbstractC22361AkM.A1Y(ecsA0e.mResultSet, iA03, 5);
                boolean zA1Y4 = AbstractC22361AkM.A1Y(ecsA0e.mResultSet, iA03, 14);
                boolean zA1Y5 = AbstractC22361AkM.A1Y(ecsA0e.mResultSet, iA03, 10);
                String strA0p = AbstractC22357AkI.A0p(ecsA0e, iA03);
                if (strA0p == null) {
                    strA0p = "";
                }
                C2N6.A07(strA0p, "profilePicUrl");
                String string3 = ecsA0e.mResultSet.getString(iA03, 21);
                String str = string3 != null ? string3 : "";
                Boolean nullableBoolean = ecsA0e.mResultSet.getNullableBoolean(iA03, 22);
                boolean zBooleanValue = nullableBoolean != null ? nullableBoolean.booleanValue() : true;
                long j = ecsA0e.mResultSet.getLong(iA03, 26);
                Long nullableLong = ecsA0e.mResultSet.getNullableLong(iA03, 35);
                Integer nullableInteger = ecsA0e.mResultSet.getNullableInteger(iA03, 38);
                String string4 = ecsA0e.mResultSet.getString(iA03, 37);
                int integer = ecsA0e.mResultSet.getInteger(iA03, 19);
                C5SY c5syA00 = C5SX.A00(ecsA0e.mResultSet.getLong(iA03, 28));
                boolean zA1Y6 = AbstractC22361AkM.A1Y(ecsA0e.mResultSet, iA03, 32);
                Integer nullableInteger2 = ecsA0e.mResultSet.getNullableInteger(iA03, 9);
                if (nullableInteger2 == null) {
                    c1cq = C1CQ.UNKNOWN;
                } else {
                    int iIntValue = nullableInteger2.intValue();
                    if (iIntValue == 0) {
                        c1cq = C1CQ.CANNOT_REQUEST;
                    } else if (iIntValue == 1) {
                        c1cq = C1CQ.ARE_FRIENDS;
                    } else if (iIntValue == 2) {
                        c1cq = C1CQ.INCOMING_REQUEST;
                    } else if (iIntValue == 3) {
                        c1cq = C1CQ.OUTGOING_REQUEST;
                    } else if (iIntValue == 4) {
                        c1cq = C1CQ.CAN_REQUEST;
                    }
                }
                AbstractC22360AkL.A1T(new com.facebook.messaging.communitymessaging.model.Member(c5syA00, c1cq, nullableInteger, nullableLong, string4, strA0u, strA0o, string2, strA0p, null, str, string, AbstractC93764aE.A0e("friendshipStatus", hashSetA0x, hashSetA0x), integer, j, jA07, jA0A, 0L, zA1Y6, false, z, zA1Y3, zA1Y5, false, zBooleanValue, zA1Y, zA1Y2, zA1Y4), arrayListA0t, arrayListA1S);
            }
            ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
            if (c23116AxS.A09 != C0RG.A0j || c23116AxS.A0G) {
                num = (!immutableListA0d.isEmpty() || c23116AxS.A0G) ? (c23116AxS.A0F || c23116AxS.A0G) ? C0RG.A01 : C0RG.A0C : C0RG.A00;
            }
            ecsA0e.mResultSet.getCount();
            C22G c22gA0G = AbstractC22357AkI.A0G(c23116AxS.A05);
            C24750yX.A0G(num, 1);
            CSP csp = new CSP();
            csp.A01 = num;
            csp.A00 = immutableListA0d;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c22gA0G.A00(c23116AxS, csp);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0L(Object obj, Object obj2) {
        C22I c22i;
        Object objA00;
        C22388Ako c22388Ako = (C22388Ako) obj;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        ECS ecs = mailboxNullable != null ? (ECS) mailboxNullable.value : null;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (ecs != null) {
            int iA04 = C18N.A04(ecs);
            for (int i = 0; i < iA04; i++) {
                String strA0p = AbstractC22357AkI.A0p(ecs, i);
                long j = ecs.mResultSet.getLong(i, 0);
                String strA0n = AbstractC22357AkI.A0n(ecs, i);
                String string = ecs.mResultSet.getString(i, 2);
                if (strA0p != null && strA0n != null && string != null) {
                    arrayListA0t.add(new C23950BSn(j, strA0p, 2, strA0n, string));
                }
            }
            if (C18N.A04(ecs) == arrayListA0t.size()) {
                c22i = (C22I) c22388Ako.A00;
                objA00 = new C93844aN(new C22571Anq((List) arrayListA0t, 10));
            } else {
                c22i = (C22I) c22388Ako.A00;
                objA00 = C23227AzL.A00(new Exception());
            }
        }
        c22i.A05(objA00);
    }

    public static void A0M(Object obj, Object obj2) {
        C22388Ako c22388Ako = (C22388Ako) obj;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        C24750yX.A0G(mailboxNullable, 0);
        Object obj3 = mailboxNullable.value;
        if (obj3 != null) {
            ECS ecs = (ECS) obj3;
            boolean z = false;
            Iterable iterableA09 = AbstractC066207a.A09(0, C18N.A04(ecs));
            if (!(iterableA09 instanceof Collection) || !((Collection) iterableA09).isEmpty()) {
                Iterator it = iterableA09.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (ecs.mResultSet.getInteger(AbstractC22352AkD.A03(it), 1) == 22) {
                        z = true;
                        break;
                    }
                }
            }
            C27324Csg c27324Csg = (C27324Csg) c22388Ako.A00;
            AbstractC22353AkE.A1C(AbstractC22357AkI.A0G(c27324Csg.A02), c27324Csg.A01, z);
        }
    }

    public static void A0N(Object obj, Object obj2) {
        C22388Ako c22388Ako = (C22388Ako) obj;
        ECS ecs = (ECS) AbstractC22359AkK.A0z(obj2);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (ecs != null) {
            int iA04 = C18N.A04(ecs);
            for (int i = 0; i < iA04; i++) {
                String strA0p = AbstractC22357AkI.A0p(ecs, i);
                if (strA0p != null) {
                    arrayListA0t.add(new C23950BSn(AbstractC22358AkJ.A0A(ecs, i), strA0p, AbstractC22357AkI.A0s(ecs, i), AbstractC22357AkI.A0o(ecs, i)));
                }
            }
        }
        CZR czr = (CZR) c22388Ako.A00;
        AbstractC22357AkI.A0G(czr.A0A).A00(czr.A04, arrayListA0t);
    }

    public static void A0O(Object obj, Object obj2) {
        String str;
        C22I c22i;
        Object objA00;
        EnumC25951CKx enumC25951CKx;
        C22388Ako c22388Ako = (C22388Ako) obj;
        C26105CRy c26105CRy = (C26105CRy) obj2;
        Number number = null;
        if (c26105CRy != null) {
            str = c26105CRy.A01;
            number = c26105CRy.A00;
        } else {
            str = null;
        }
        if (str != null) {
            c22i = (C22I) c22388Ako.A00;
            if (number != null) {
                int iIntValue = number.intValue();
                EnumC25951CKx[] enumC25951CKxArrValues = EnumC25951CKx.values();
                int length = enumC25951CKxArrValues.length;
                for (int i = 0; i < length; i++) {
                    enumC25951CKx = enumC25951CKxArrValues[i];
                    if (C24750yX.areEqual(enumC25951CKx.status, Integer.valueOf(iIntValue))) {
                        break;
                    }
                }
                enumC25951CKx = EnumC25951CKx.A04;
                C26211CYs c26211CYs = new C26211CYs();
                c26211CYs.A01 = str;
                c26211CYs.A00 = enumC25951CKx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA00 = new C93844aN(c26211CYs);
            } else {
                enumC25951CKx = EnumC25951CKx.A04;
                C26211CYs c26211CYs2 = new C26211CYs();
                c26211CYs2.A01 = str;
                c26211CYs2.A00 = enumC25951CKx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA00 = new C93844aN(c26211CYs2);
            }
        } else {
            C18960nH.A0E("EncryptedBackupsManagerApi", "EncryptedBackups fetchHSMVirtualDeviceInfo fails.");
            c22i = (C22I) c22388Ako.A00;
            objA00 = C23227AzL.A00(new FetchHSMVirtualDeviceInfoException());
        }
        c22i.A05(objA00);
    }

    public static void A0P(Object obj, Object obj2) {
        String strA0p;
        C22388Ako c22388Ako = (C22388Ako) obj;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
        if (ecsA0e != null) {
            C23116AxS c23116AxS = (C23116AxS) c22388Ako.A00;
            if (C18N.A04(ecsA0e) > 0) {
                c23116AxS.A0C = AbstractC22357AkI.A0o(ecsA0e, 0);
                c23116AxS.A0G = ecsA0e.mResultSet.getBoolean(0, 0);
                c23116AxS.A0F = ecsA0e.mResultSet.getBoolean(0, 1);
                strA0p = AbstractC22357AkI.A0p(ecsA0e, 0);
            } else {
                strA0p = "";
                c23116AxS.A0C = "";
                c23116AxS.A0G = false;
                c23116AxS.A0F = true;
            }
            c23116AxS.A0B = strA0p;
            C23116AxS.A00(c23116AxS);
        }
    }

    public static void A0Q(Object obj, Object obj2) {
        Integer num;
        Integer num2;
        int i;
        String str;
        int i2;
        C22388Ako c22388Ako = (C22388Ako) obj;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
        if (ecsA0e == null || C18N.A04(ecsA0e) == 0) {
            return;
        }
        Integer num3 = C0RG.A00;
        int iA04 = C18N.A04(ecsA0e);
        Long lValueOf = null;
        for (int i3 = 0; i3 < iA04; i3++) {
            int integer = ecsA0e.mResultSet.getInteger(i3, 5);
            Integer[] numArrA00 = C0RG.A00(3);
            int length = numArrA00.length;
            int i4 = 0;
            while (true) {
                if (i4 < length) {
                    num = numArrA00[i4];
                    switch (num.intValue()) {
                        case 1:
                            i2 = 1;
                            break;
                        case 2:
                            i2 = 2;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    if (i2 != integer) {
                        i4++;
                    }
                } else {
                    num = num3;
                }
            }
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                String strA0q = AbstractC22357AkI.A0q(ecsA0e, i3);
                C24750yX.A0C(strA0q);
                Integer[] numArrA002 = C0RG.A00(2);
                int length2 = numArrA002.length;
                int i5 = 0;
                while (true) {
                    if (i5 < length2) {
                        num2 = numArrA002[i5];
                        if (!(1 - num2.intValue() != 0 ? "INTEGER" : "STRING").equals(strA0q)) {
                            i5++;
                        }
                    } else {
                        num2 = C0RG.A01;
                    }
                }
                if (num2 == num3) {
                    lValueOf = ecsA0e.mResultSet.getNullableLong(i3, 2);
                } else if (num2 == C0RG.A01) {
                    try {
                        String strA16 = AbstractC93734aB.A16(ecsA0e, i3, 3);
                        lValueOf = strA16 != null ? Long.valueOf(Long.parseLong(strA16)) : null;
                    } catch (NumberFormatException unused) {
                    }
                }
            } else if (iIntValue == 2) {
                String strA162 = AbstractC93734aB.A16(ecsA0e, i3, 3);
                if (strA162 == null) {
                    strA162 = "";
                }
                Integer[] numArrA003 = C0RG.A00(3);
                int length3 = numArrA003.length;
                while (true) {
                    if (i < length3) {
                        num3 = numArrA003[i];
                        switch (num3.intValue()) {
                            case 1:
                                str = "win";
                                break;
                            case 2:
                                str = "lose";
                                break;
                            default:
                                str = "ongoing";
                                break;
                        }
                        i = str.equals(strA162) ? 0 : i + 1;
                    } else {
                        num3 = num3;
                    }
                }
            } else if (iIntValue != 0) {
                throw C18N.A16();
            }
        }
        while (!AbstractC22355AkG.A1a(new BTS(num3, lValueOf), ((C23156Ay8) c22388Ako.A00).A0G)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0049 A[PHI: r13
      0x0049: PHI (r13v4 boolean) = (r13v1 boolean), (r13v5 boolean) binds: [B:67:0x0047, B:65:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00c0 A[PHI: r13
      0x00c0: PHI (r13v2 boolean) = (r13v1 boolean), (r13v4 boolean), (r13v4 boolean) binds: [B:67:0x0047, B:69:0x004d, B:73:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0R(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        C22388Ako c22388Ako = (C22388Ako) obj;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
        if (ecsA0e != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (C18N.A04(ecsA0e) > 0) {
                D55 d55 = (D55) c22388Ako.A00;
                if (d55.A01 != null) {
                    C4GJ c4gjA0Z = AbstractC22356AkH.A0Z(d55.A08);
                    InterfaceC76223ei interfaceC76223ei = d55.A01;
                    C24750yX.A0K(interfaceC76223ei, "null cannot be cast to non-null type com.facebook.msys.mca.Mailbox.StoredProcedureChangedListener");
                    AbstractC45281yp.A01(interfaceC76223ei, c4gjA0Z);
                }
                int iA04 = C18N.A04(ecsA0e);
                for (int i = 0; i < iA04; i++) {
                    String strA0r = AbstractC22357AkI.A0r(ecsA0e, i);
                    if (strA0r == null || strA0r.length() == 0) {
                        z = false;
                        if (strA0r != null) {
                            z2 = strA0r.length() != 0 && (AbstractC18130li.A0V(strA0r, "is_mandatory", false) || AbstractC18130li.A0V(strA0r, AbstractC56223RyW.A00(11), false));
                        }
                    } else {
                        z = true;
                        if (!AbstractC22354AkF.A1a(strA0r, "is_mandatory")) {
                        }
                    }
                    if (strA0r == null || strA0r.length() == 0 || !AbstractC22354AkF.A1a(strA0r, "community_image")) {
                        long j = ecsA0e.mResultSet.getLong(i, 0);
                        String strA0n = AbstractC22357AkI.A0n(ecsA0e, i);
                        C24750yX.A0C(strA0n);
                        String strA0o = AbstractC22357AkI.A0o(ecsA0e, i);
                        C24750yX.A0C(strA0o);
                        String strA0s = AbstractC22357AkI.A0s(ecsA0e, i);
                        if (strA0s == null) {
                            strA0s = "";
                        }
                        ChatTemplate chatTemplate = new ChatTemplate();
                        chatTemplate.A00 = j;
                        chatTemplate.A02 = strA0n;
                        chatTemplate.A01 = strA0o;
                        chatTemplate.A03 = strA0s;
                        chatTemplate.A04 = !z;
                        chatTemplate.A05 = z2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(chatTemplate);
                    } else {
                        String strA0s2 = AbstractC22357AkI.A0s(ecsA0e, i);
                        AbstractC22357AkI.A0G(d55.A06).A00(d55.A04, strA0s2 != null ? strA0s2 : "");
                    }
                }
                AbstractC22357AkI.A0G(d55.A06).A00(d55.A02, arrayListA0t);
            }
        }
    }

    public static void A0S(Object obj, Object obj2) {
        C22388Ako c22388Ako = (C22388Ako) obj;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
        if (ecsA0e != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (C18N.A04(ecsA0e) > 0) {
                int iA04 = C18N.A04(ecsA0e);
                for (int i = 0; i < iA04; i++) {
                    long j = ecsA0e.mResultSet.getLong(i, 0);
                    String strA0q = AbstractC22357AkI.A0q(ecsA0e, i);
                    C24750yX.A0C(strA0q);
                    String strA0r = AbstractC22357AkI.A0r(ecsA0e, i);
                    String strA0s = AbstractC22357AkI.A0s(ecsA0e, i);
                    String str = "";
                    if (strA0s == null) {
                        strA0s = "";
                    }
                    String strA0p = AbstractC22357AkI.A0p(ecsA0e, i);
                    if (strA0p != null) {
                        str = strA0p;
                    }
                    String strA0o = AbstractC22357AkI.A0o(ecsA0e, i);
                    C24750yX.A0C(strA0o);
                    int integer = ecsA0e.mResultSet.getInteger(i, 8);
                    long j2 = ecsA0e.mResultSet.getLong(i, 9);
                    long jA0A = AbstractC22358AkJ.A0A(ecsA0e, i);
                    long jA0A2 = AbstractC93754aD.A0A(ecsA0e.mResultSet.getNullableLong(i, 10));
                    BQW bqw = new BQW();
                    bqw.A04 = j;
                    bqw.A09 = strA0q;
                    bqw.A08 = strA0r;
                    bqw.A07 = strA0s;
                    bqw.A06 = str;
                    bqw.A05 = strA0o;
                    bqw.A00 = integer;
                    bqw.A01 = j2;
                    bqw.A03 = jA0A;
                    bqw.A02 = jA0A2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(bqw);
                }
            }
            D3L d3l = (D3L) c22388Ako.A00;
            AbstractC22357AkI.A0G(d3l.A03).A00(d3l.A02, arrayListA0t);
        }
    }

    public static void A0T(Object obj, Object obj2) {
        C22388Ako c22388Ako = (C22388Ako) obj;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
        if (ecsA0e != null) {
            AbstractC23113AxP abstractC23113AxP = (AbstractC23113AxP) c22388Ako.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C066307b c066307bA14 = AbstractC22359AkK.A14(ecsA0e);
            ArrayList arrayListA1S = AnonymousClass177.A1S(c066307bA14);
            Iterator it = c066307bA14.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                long jA07 = AbstractC22353AkE.A07(ecsA0e, iA03, 0);
                String strA0n = AbstractC22357AkI.A0n(ecsA0e, iA03);
                C24750yX.A0C(strA0n);
                String strA0r = AbstractC22357AkI.A0r(ecsA0e, iA03);
                C24750yX.A0C(strA0r);
                String strA0t = AbstractC22357AkI.A0t(ecsA0e, iA03);
                C24750yX.A0C(strA0t);
                String strA0p = AbstractC22357AkI.A0p(ecsA0e, iA03);
                C24750yX.A0C(strA0p);
                String strA0q = AbstractC22357AkI.A0q(ecsA0e, iA03);
                C24750yX.A0C(strA0q);
                String strA0o = AbstractC22357AkI.A0o(ecsA0e, iA03);
                C24750yX.A0C(strA0o);
                int integer = ecsA0e.mResultSet.getInteger(iA03, 10);
                String strA0w = AbstractC22357AkI.A0w(ecsA0e, iA03);
                C24750yX.A0C(strA0w);
                DirectInvitePresetModel directInvitePresetModel = new DirectInvitePresetModel();
                directInvitePresetModel.A01 = jA07;
                directInvitePresetModel.A05 = strA0n;
                directInvitePresetModel.A03 = strA0r;
                directInvitePresetModel.A07 = strA0t;
                directInvitePresetModel.A02 = strA0p;
                directInvitePresetModel.A04 = strA0q;
                directInvitePresetModel.A08 = strA0o;
                directInvitePresetModel.A00 = integer;
                directInvitePresetModel.A06 = strA0w;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22360AkL.A1T(directInvitePresetModel, arrayListA0t, arrayListA1S);
            }
            abstractC23113AxP.A00(ImmutableList.copyOf((Collection) arrayListA0t));
        }
    }

    public static void A0U(Object obj, Object obj2) {
        View viewFindViewById;
        C27108Coz c27108Coz = (C27108Coz) ((C22388Ako) obj).A00;
        if (((C5RU) obj2).A00 == 0) {
            AdminAssistUnsendMessageUpsellBottomSheet adminAssistUnsendMessageUpsellBottomSheet = c27108Coz.A00;
            CHG chg = MigBottomSheetDialogFragment.A00;
            C273418w c273418wA01 = C273318u.A01(adminAssistUnsendMessageUpsellBottomSheet.requireContext(), 67082);
            MigColorScheme migColorSchemeA0k = AbstractC22362AkN.A0k(adminAssistUnsendMessageUpsellBottomSheet);
            FragmentActivity activity = adminAssistUnsendMessageUpsellBottomSheet.getActivity();
            if (activity == null || (viewFindViewById = activity.findViewById(R.id.content)) == null) {
                throw AnonymousClass001.A0O();
            }
            Context context = viewFindViewById.getContext();
            C273418w c273418wA00 = C273318u.A00(82100);
            if (adminAssistUnsendMessageUpsellBottomSheet.getContext() != null) {
                AbstractC165627oS.A0N().A04(new RunnableC28897DiY(context, viewFindViewById, c273418wA01, c273418wA00, adminAssistUnsendMessageUpsellBottomSheet, migColorSchemeA0k));
            }
        }
        List list = c27108Coz.A01;
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashMapA0s.put("command_sequence_type", String.valueOf(((AdminAssistCommandSequence) it.next()).A01));
        }
        AdminAssistUnsendMessageUpsellBottomSheet adminAssistUnsendMessageUpsellBottomSheet2 = c27108Coz.A00;
        CHG chg2 = MigBottomSheetDialogFragment.A00;
        AbstractC22357AkI.A0S(adminAssistUnsendMessageUpsellBottomSheet2.A06).A03(new CommunityMessagingLoggerModel(null, null, adminAssistUnsendMessageUpsellBottomSheet2.A02, adminAssistUnsendMessageUpsellBottomSheet2.A03, null, null, "add_to_admin_assist_button", "admin_assit_upsell_bottomsheet", "add_admin_assist_rules", "thread_view", null, linkedHashMapA0s));
        adminAssistUnsendMessageUpsellBottomSheet2.A0z();
    }

    public static void A0V(Object obj, Object obj2) {
        C22I c22i;
        Object objA00;
        C22388Ako c22388Ako = (C22388Ako) obj;
        List list = (List) AbstractC22359AkK.A0z(obj2);
        if (list != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj3 : list) {
                if (obj3 instanceof Map) {
                    Map map = (Map) obj3;
                    String strA02 = A02(C0RG.A00, map);
                    String strA022 = A02(C0RG.A0C, map);
                    String strA023 = A02(C0RG.A01, map);
                    String strA024 = A02(C0RG.A0N, map);
                    String strA025 = A02(C0RG.A0Y, map);
                    if (strA02 != null && strA02.length() > 0) {
                        OneTimeCodeDevice oneTimeCodeDevice = new OneTimeCodeDevice();
                        oneTimeCodeDevice.A00 = strA02;
                        oneTimeCodeDevice.A01 = strA023;
                        oneTimeCodeDevice.A02 = strA022;
                        oneTimeCodeDevice.A04 = strA024;
                        oneTimeCodeDevice.A03 = strA025;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(oneTimeCodeDevice);
                    }
                }
            }
            c22i = (C22I) c22388Ako.A00;
            objA00 = new C93844aN(arrayListA0t);
        } else {
            c22i = (C22I) c22388Ako.A00;
            objA00 = C23227AzL.A00(null);
        }
        c22i.A05(objA00);
    }

    @NeverInline
    public static void A0W(Object obj, Object obj2) {
        ECS ecs;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        ThreadSettingsAiBotProfileDataLoader threadSettingsAiBotProfileDataLoader = (ThreadSettingsAiBotProfileDataLoader) ((C22388Ako) obj).A00;
        if (!threadSettingsAiBotProfileDataLoader.A03.get() || (ecs = (ECS) mailboxNullable.value) == null) {
            return;
        }
        C34131G8i c34131G8i = threadSettingsAiBotProfileDataLoader.A02;
        AnonymousClass289 anonymousClass289 = C5TO.A0D;
        c34131G8i.A00(A01(ecs.mResultSet, ecs), null);
    }

    @NeverInline
    public static void A0X(Object obj, Object obj2) {
        C5TO c5toA01;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
        Function1 function1 = (Function1) ((C22388Ako) obj).A00;
        if (ecsA0e == null) {
            c5toA01 = null;
        } else {
            AnonymousClass289 anonymousClass289 = C5TO.A0D;
            c5toA01 = A01(ecsA0e.mResultSet, ecsA0e);
        }
        function1.invoke(c5toA01);
    }

    public static void A0Y(Object obj, Object obj2, int i) {
        Handler handlerA09;
        Runnable runnableC28763DgO;
        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation;
        EnumC25958CLe enumC25958CLe;
        CZT czt;
        Integer num;
        Integer nullableInteger;
        CKA ckaValueOf;
        ThreadKey threadKey;
        ThreadSummary threadSummary;
        ThreadKey threadKey2;
        String strA0n;
        Integer numValueOf;
        switch (i) {
            case 96:
            case 97:
                ((AbstractC62992t9) ((C22388Ako) obj2).A00).set(((MailboxNullable) obj).value);
                break;
            case 99:
                A0A(obj, obj2);
                break;
            case 100:
                String strA0v = AbstractC22356AkH.A0v(obj);
                C27554CxP c27554CxP = (C27554CxP) ((C22388Ako) obj2).A00;
                c27554CxP.A07.A01(strA0v);
                try {
                    ckaValueOf = CKA.valueOf(strA0v);
                } catch (IllegalArgumentException unused) {
                    ckaValueOf = CKA.A04;
                }
                c27554CxP.A01(ckaValueOf, CJ0.A03);
                break;
            case 101:
                Mailbox mailbox = (Mailbox) obj;
                C24750yX.A0G(mailbox, 0);
                mailbox.addStoredProcedureChangedListener((AbstractC63362tn) ((C22388Ako) obj2).A00);
                break;
            case 102:
                ((MailboxCallback) ((C22388Ako) obj2).A00).onCompletion(new MailboxNullable(Integer.valueOf(AnonymousClass001.A1U(obj) ? 1 : 0)));
                break;
            case 103:
                C22388Ako c22388Ako = (C22388Ako) obj2;
                if (AbstractC22359AkK.A0z(obj) != null) {
                    AbstractC165627oS.A0N().A06(new RunnableC28620Ddv((C137236bs) c22388Ako.A00));
                    break;
                }
                break;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 105:
                A09(obj, obj2);
                break;
            case 106:
                A0E(obj, obj2);
                break;
            case 107:
                A0B(obj, obj2);
                break;
            case 110:
                A08(obj, obj2);
                break;
            case 111:
                A0D(obj, obj2);
                break;
            case 112:
                C22388Ako c22388Ako2 = (C22388Ako) obj2;
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                ECS ecs = null;
                if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null || (numValueOf = Integer.valueOf(C18N.A04(ecs))) == null || numValueOf.intValue() != 0) {
                    B4H b4h = (B4H) c22388Ako2.A00;
                    if (ecs == null || (strA0n = AbstractC22357AkI.A0n(ecs, 0)) == null) {
                        strA0n = "";
                    }
                    b4h.A04 = strA0n;
                    b4h.A05 = ecs != null ? AbstractC165627oS.A1V(ecs.mResultSet.getBoolean(0, 2) ? 1 : 0) : false;
                    B4H.A01(b4h);
                    break;
                }
                break;
            case 113:
                C22388Ako c22388Ako3 = (C22388Ako) obj2;
                int i2 = ((C5RU) obj).A00;
                if (i2 == 0) {
                    ThreadSummary threadSummary2 = (ThreadSummary) c22388Ako3.A00;
                    if (threadSummary2 != null && (threadKey = threadSummary2.A0i) != null) {
                        C22369AkV.A02(CO7.A0S, Long.valueOf(threadKey.A04), 139, 80, 3);
                        break;
                    }
                } else if (i2 == 1 && (threadSummary = (ThreadSummary) c22388Ako3.A00) != null && (threadKey2 = threadSummary.A0i) != null) {
                    C22369AkV.A02(CO7.A0S, Long.valueOf(threadKey2.A04), 140, 80, 3);
                    break;
                }
                break;
            case 114:
                C22388Ako c22388Ako4 = (C22388Ako) obj2;
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                boolean zA1V = false;
                if (ecsA0n != null && (nullableInteger = ecsA0n.mResultSet.getNullableInteger(0, 68)) != null) {
                    zA1V = AbstractC165627oS.A1V(nullableInteger.intValue());
                }
                C25725C6x c25725C6x = (C25725C6x) c22388Ako4.A00;
                c25725C6x.A07 = zA1V;
                handlerA09 = AnonymousClass001.A09();
                runnableC28763DgO = new RunnableC28631DeG(c25725C6x);
                handlerA09.post(runnableC28763DgO);
                break;
            case 116:
                A0F(obj, obj2);
                break;
            case 117:
                C22388Ako c22388Ako5 = (C22388Ako) obj2;
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                ((AbstractC62992t9) c22388Ako5.A00).set(ecsA0e != null ? Long.valueOf(ecsA0e.mResultSet.getLong(0, 0)) : null);
                break;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                AbstractC22352AkD.A1R(((C22388Ako) obj2).A00);
                break;
            case 122:
                A06(obj, obj2);
                break;
            case 123:
                C25751CBp c25751CBp = (C25751CBp) obj;
                C27367CtX c27367CtX = (C27367CtX) ((C22388Ako) obj2).A00;
                if (c27367CtX.A09) {
                    c25751CBp.addResultCallback(C273418w.A0E(c27367CtX.A05), A00(c27367CtX, 122));
                    c27367CtX.A07 = c25751CBp;
                    break;
                }
                break;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                A07(obj, obj2);
                break;
            case 126:
                C25750CBo c25750CBo = (C25750CBo) obj;
                CW8 cw8 = (CW8) ((C22388Ako) obj2).A00;
                if (cw8.A0B) {
                    c25750CBo.addResultCallback(C273418w.A0E(cw8.A05), A00(cw8, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
                    cw8.A08 = c25750CBo;
                    break;
                }
                break;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                czt = ((AdvancedCryptoSharedLinksTabContentImplementation) ((C22388Ako) obj2).A00).A0C;
                num = C0RG.A0j;
                EnumC25958CLe enumC25958CLe2 = AdvancedCryptoSharedLinksTabContentImplementation.A0L;
                czt.A0A(enumC25958CLe2, num);
                czt.A08(enumC25958CLe2);
                break;
            case 128:
                czt = ((AdvancedCryptoSharedLinksTabContentImplementation) ((C22388Ako) obj2).A00).A0C;
                num = C0RG.A01;
                EnumC25958CLe enumC25958CLe22 = AdvancedCryptoSharedLinksTabContentImplementation.A0L;
                czt.A0A(enumC25958CLe22, num);
                czt.A08(enumC25958CLe22);
                break;
            case 129:
                advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) ((C22388Ako) obj2).A00;
                CZT czt2 = advancedCryptoSharedMediaTabContentImplementation.A0I;
                Integer num2 = C0RG.A0j;
                enumC25958CLe = AdvancedCryptoSharedMediaTabContentImplementation.A0l;
                czt2.A0A(enumC25958CLe, num2);
                advancedCryptoSharedMediaTabContentImplementation.A0j = false;
                advancedCryptoSharedMediaTabContentImplementation.A0G.A00(enumC25958CLe);
                break;
            case 130:
                advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) ((C22388Ako) obj2).A00;
                CZT czt3 = advancedCryptoSharedMediaTabContentImplementation.A0I;
                Integer num3 = C0RG.A01;
                enumC25958CLe = AdvancedCryptoSharedMediaTabContentImplementation.A0l;
                czt3.A0A(enumC25958CLe, num3);
                czt3.A08(enumC25958CLe);
                advancedCryptoSharedMediaTabContentImplementation.A0j = false;
                advancedCryptoSharedMediaTabContentImplementation.A0G.A00(enumC25958CLe);
                break;
            case 133:
                C5RU c5ru = (C5RU) obj;
                C24750yX.A0G(c5ru, 0);
                ((Function1) ((C22388Ako) obj2).A00).invoke(new BTN(20, c5ru.A01, AnonymousClass001.A1O(c5ru.A00)));
                break;
            case 135:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                C25724C6v c25724C6v = (C25724C6v) ((C22388Ako) obj2).A00;
                C273418w.A0E(c25724C6v.A08).execute(new RunnableC28761DgM(c25724C6v, mailboxNullable2));
                break;
            case 138:
                A0C(obj, obj2);
                break;
            case 139:
                Function1 function1 = (Function1) ((C22388Ako) obj2).A00;
                C24750yX.A0F(obj);
                function1.invoke(obj);
                break;
            case 141:
                B43 b43 = (B43) ((C22388Ako) obj2).A00;
                handlerA09 = b43.A0F;
                runnableC28763DgO = new RunnableC28763DgO(b43, (MailboxNullable) obj);
                handlerA09.post(runnableC28763DgO);
                break;
            case 149:
                C24750yX.A0K(obj, C18M.A00(1));
                ((AbstractC62992t9) ((C22388Ako) obj2).A00).set(obj);
                break;
            case 156:
                C22388Ako c22388Ako6 = (C22388Ako) obj2;
                if (((C5RU) obj).A00 == 0) {
                    AbstractC22352AkD.A1S(c22388Ako6.A00);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:418:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x03ec A[PHI: r1
      0x03ec: PHI (r1v74 com.facebook.msys.mca.MailboxObservableImpl) = 
      (r1v22 com.facebook.msys.mca.MailboxObservableImpl)
      (r1v38 com.facebook.msys.mca.MailboxObservableImpl)
      (r1v40 com.facebook.msys.mca.MailboxObservableImpl)
      (r1v42 com.facebook.msys.mca.MailboxObservableImpl)
      (r1v76 com.facebook.msys.mca.MailboxObservableImpl)
     binds: [B:466:0x03e4, B:442:0x0347, B:439:0x0334, B:436:0x0321, B:350:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x04ea A[PHI: r2 r11
      0x04ea: PHI (r2v16 X.22I) = (r2v3 X.22I), (r2v5 X.22I), (r2v7 X.22I), (r2v14 X.22I), (r2v20 X.22I) binds: [B:506:0x04e6, B:502:0x04d0, B:499:0x04ba, B:489:0x047a, B:485:0x0446] A[DONT_GENERATE, DONT_INLINE]
      0x04ea: PHI (r11v7 java.lang.Object) = 
      (r11v44 java.lang.Object)
      (r11v45 java.lang.Object)
      (r11v46 java.lang.Object)
      (r11v47 java.lang.Object)
      (r11v48 java.lang.Object)
     binds: [B:506:0x04e6, B:502:0x04d0, B:499:0x04ba, B:489:0x047a, B:485:0x0446] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        E7U e7u;
        boolean zBooleanValue;
        C22I c22i;
        Object c93844aN;
        boolean z;
        Object objA0K;
        MailboxObservableImpl mailboxObservableImpl;
        Object cc7;
        String string;
        AbstractC62992t9 abstractC62992t9;
        Object objValueOf;
        Function1 function1;
        BR6 br6;
        InterfaceC09350Kg interfaceC09350Kg;
        Object objValueOf2;
        int i = this.f868$t;
        switch (i) {
            case 0:
            case 8:
            case 9:
                c22i = (C22I) this.A00;
                c93844aN = new C93844aN(obj);
                c22i.A05(c93844aN);
                break;
            case 1:
                A0O(this, obj);
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue2 = bool.booleanValue();
                c22i = (C22I) this.A00;
                objA0K = bool;
                c93844aN = !zBooleanValue2 ? C23227AzL.A00(new AutoRestoreOptOutException()) : new C93844aN(objA0K);
                c22i.A05(c93844aN);
                break;
            case 3:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue3 = bool2.booleanValue();
                c22i = (C22I) this.A00;
                objA0K = bool2;
                if (!zBooleanValue3) {
                    c93844aN = C23227AzL.A00(new AutoRestoreOptOutException());
                }
                c22i.A05(c93844aN);
                break;
            case 4:
                if (AnonymousClass001.A1U(obj)) {
                    c22i = (C22I) this.A00;
                    z = true;
                } else {
                    C18960nH.A0E("EncryptedBackupsManagerApi", "EncryptedBackups upsertPasskeyVirtualDeviceData fails.");
                    c22i = (C22I) this.A00;
                    z = false;
                }
                c93844aN = new C93844aN(Boolean.valueOf(z));
                c22i.A05(c93844aN);
                break;
            case 5:
            case 10:
            case 61:
            case 62:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                ((Mailbox) obj).addStoredProcedureChangedListener((InterfaceC76223ei) this.A00);
                break;
            case 6:
                boolean zA1U = AnonymousClass001.A1U(obj);
                c22i = (C22I) this.A00;
                if (zA1U) {
                    objA0K = AnonymousClass001.A0K();
                    c22i.A05(c93844aN);
                    break;
                } else {
                    c93844aN = C23227AzL.A00(new SendRecoveryCodeException());
                    c22i.A05(c93844aN);
                }
            case 7:
                A0V(this, obj);
                break;
            case 11:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                c22i = (C22I) this.A00;
                if (zA1U2) {
                    objA0K = C0Es.A00;
                    c22i.A05(c93844aN);
                    break;
                } else {
                    c93844aN = C23227AzL.A00(null);
                    c22i.A05(c93844aN);
                }
            case 12:
                C26128CSz c26128CSz = (C26128CSz) obj;
                if (c26128CSz != null) {
                    c22i = (C22I) this.A00;
                    boolean z2 = c26128CSz.A01;
                    String str = c26128CSz.A00;
                    C26215CYw c26215CYw = new C26215CYw();
                    c26215CYw.A01 = z2;
                    c26215CYw.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    objA0K = c26215CYw;
                    c22i.A05(c93844aN);
                    break;
                } else {
                    C18960nH.A0E("EncryptedBackupOneTimeCodeStorageManager", "shouldGenerateCodeWithClientType failed");
                    c22i = (C22I) this.A00;
                    c93844aN = C23227AzL.A00(new C26030COx());
                    c22i.A05(c93844aN);
                }
            case 13:
                CQLResultSet cQLResultSet = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((DT2) this.A00).A03;
                cc7 = null;
                if (cQLResultSet != null) {
                    cc7 = new CC7(cQLResultSet);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 14:
                CQLResultSet cQLResultSet2 = (CQLResultSet) obj;
                mailboxObservableImpl = ((C22623Aoj) this.A00).A01;
                cc7 = null;
                if (cQLResultSet2 != null) {
                    cc7 = new C25756CBu(cQLResultSet2);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 15:
                CQLResultSet cQLResultSet3 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C22570Anp) this.A00).A02;
                cc7 = null;
                if (cQLResultSet3 != null) {
                    cc7 = new C25757CBv(cQLResultSet3);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 16:
                CQLResultSet cQLResultSet4 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((DT2) this.A00).A03;
                cc7 = null;
                if (cQLResultSet4 != null) {
                    cc7 = new C25755CBt(cQLResultSet4);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 17:
                CQLResultSet cQLResultSet5 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((DT2) this.A00).A03;
                cc7 = cQLResultSet5 != null ? new CCD(cQLResultSet5) : null;
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 18:
                CQLResultSet cQLResultSet6 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C22493AmX) this.A00).A02;
                cc7 = null;
                if (cQLResultSet6 != null) {
                    cc7 = new CCH(cQLResultSet6);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 19:
                CQLResultSet cQLResultSet7 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C22492AmW) this.A00).A02;
                cc7 = null;
                if (cQLResultSet7 != null) {
                    cc7 = new C94664c0(cQLResultSet7);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 20:
                CQLResultSet cQLResultSet8 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((DTH) this.A00).A05;
                cc7 = null;
                if (cQLResultSet8 != null) {
                    cc7 = new CCF(cQLResultSet8);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 21:
                CQLResultSet cQLResultSet9 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C22570Anp) this.A00).A02;
                cc7 = null;
                if (cQLResultSet9 != null) {
                    cc7 = new CCB(cQLResultSet9);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 22:
                CQLResultSet cQLResultSet10 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C22493AmX) this.A00).A01;
                cc7 = null;
                if (cQLResultSet10 != null) {
                    cc7 = new C124525te(cQLResultSet10);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 23:
                CQLResultSet cQLResultSet11 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((DT4) this.A00).A03;
                cc7 = null;
                if (cQLResultSet11 != null) {
                    cc7 = new CCE(cQLResultSet11);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 24:
                CQLResultSet cQLResultSet12 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((DT3) this.A00).A03;
                cc7 = null;
                if (cQLResultSet12 != null) {
                    cc7 = new C25761CBz(cQLResultSet12);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 25:
                CQLResultSet cQLResultSet13 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((DTI) this.A00).A04;
                if (cQLResultSet13 != null) {
                    cc7 = new CC3(cQLResultSet13);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 26:
                CQLResultSet cQLResultSet14 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C22570Anp) this.A00).A01;
                if (cQLResultSet14 != null) {
                    cc7 = new CC4(cQLResultSet14);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 27:
                CQLResultSet cQLResultSet15 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C22570Anp) this.A00).A01;
                if (cQLResultSet15 != null) {
                    cc7 = new CC2(cQLResultSet15);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 28:
                Object obj2 = ((MailboxNullable) obj).value;
                if (obj2 != null) {
                    Da4 da4 = (Da4) this.A00;
                    AbstractC140736iB.A01(da4.A00, new DLw(da4, obj2, 1), da4.A02);
                    break;
                }
                break;
            case 29:
                A0X(this, obj);
                break;
            case 30:
                A0Q(this, obj);
                break;
            case 31:
                A04((MailboxObservableImpl) obj, this.A00, 30);
                break;
            case 32:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null) {
                    try {
                        ECS ecs = (ECS) mailboxNullable.value;
                        string = ecs != null ? ecs.mResultSet.getString(0, 82) : null;
                    } catch (IllegalArgumentException e) {
                        ((AbstractC62992t9) this.A00).setException(e);
                        return;
                    }
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (string != null && string.length() != 0) {
                    arrayListA0t.add(string);
                    ((AbstractC62992t9) this.A00).set(arrayListA0t);
                    break;
                } else {
                    ((AbstractC62992t9) this.A00).setException(new IllegalArgumentException());
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                A0W(this, obj);
                break;
            case 34:
                A0U(this, obj);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null && C18N.A04(ecsA0e) != 0) {
                    Long nullableLong = ecsA0e.mResultSet.getNullableLong(0, 26);
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    objValueOf = Boolean.valueOf(nullableLong == null || nullableLong.longValue() > 0);
                    abstractC62992t9.set(objValueOf);
                    break;
                } else {
                    ((AbstractC62992t9) this.A00).setException(AnonymousClass001.A0T(C18M.A00(38)));
                    break;
                }
                break;
            case 36:
                if (obj != null) {
                    D55 d55 = (D55) this.A00;
                    d55.A01 = new C22497Amb(d55, 0);
                    C4GJ c4gjA0Z = AbstractC22356AkH.A0Z(d55.A08);
                    InterfaceC76223ei interfaceC76223ei = d55.A01;
                    C24750yX.A0K(interfaceC76223ei, "null cannot be cast to non-null type com.facebook.msys.mca.Mailbox.StoredProcedureChangedListener");
                    AbstractC45281yp.A00(interfaceC76223ei, c4gjA0Z);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 != null) {
                    D55 d552 = (D55) this.A00;
                    Number number = (Number) mailboxNullable2.value;
                    if (number != null) {
                        long jLongValue = number.longValue();
                        d552.A01(jLongValue);
                        C22G c22gA0G = AbstractC22357AkI.A0G(d552.A06);
                        MutableLiveData mutableLiveData = d552.A03;
                        C25655C0k c25655C0k = new C25655C0k();
                        c25655C0k.A00 = jLongValue;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c22gA0G.A00(mutableLiveData, c25655C0k);
                        break;
                    }
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                A0R(this, obj);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Boolean bool3 = (Boolean) obj;
                e7u = (E7U) this.A00;
                C24750yX.A0F(bool3);
                zBooleanValue = bool3.booleanValue();
                e7u.CQT(zBooleanValue);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 44:
                if (((C5RU) obj).A00 != 0) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                e7u = (E7U) this.A00;
                zBooleanValue = true;
                e7u.CQT(zBooleanValue);
                break;
            case 45:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 == null || C18N.A04(ecsA0e2) <= 0) {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    objValueOf = null;
                } else {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    Long nullableLong2 = ecsA0e2.mResultSet.getNullableLong(0, 51);
                    objValueOf = Integer.valueOf(nullableLong2 != null ? (int) nullableLong2.longValue() : 0);
                }
                abstractC62992t9.set(objValueOf);
                break;
            case 46:
                ((C28416Da8) this.A00).A06.A00(AnonymousClass001.A1U(obj) ? C0RG.A00 : C0RG.A01);
                break;
            case 47:
                Function0 function0 = (Function0) this.A00;
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                A0S(this, obj);
                break;
            case 49:
                AbstractC22352AkD.A1V(this.A00, obj);
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n == null || C18N.A04(ecsA0n) == 0) {
                    function1 = (Function1) this.A00;
                    br6 = null;
                } else {
                    long j = ecsA0n.mResultSet.getLong(0, 2);
                    long jA06 = AbstractC22353AkE.A06(ecsA0n);
                    boolean z3 = ecsA0n.mResultSet.getBoolean(0, 5);
                    function1 = (Function1) this.A00;
                    br6 = new BR6(j, jA06, z3, 1);
                }
                function1.invoke(br6);
                break;
            case 51:
                interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                objValueOf2 = Integer.valueOf(((C5RU) obj).A00);
                interfaceC09350Kg.resumeWith(objValueOf2);
                break;
            case 52:
            case 53:
            case 94:
                interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                objValueOf2 = ((MailboxNullable) obj).value;
                interfaceC09350Kg.resumeWith(objValueOf2);
                break;
            case 54:
                A0T(this, obj);
                break;
            case 55:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                C22751Ar2 c22751Ar2 = (C22751Ar2) this.A00;
                ((AbstractC63092tJ) C273418w.A0D(c22751Ar2.A03)).A0J("community_list");
                DTP dtp = (DTP) C273418w.A0D(c22751Ar2.A01);
                C24750yX.A0F(mailboxNullable3);
                dtp.onCompletion(mailboxNullable3);
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C22752Ar3 c22752Ar3 = (C22752Ar3) obj;
                C22751Ar2 c22751Ar22 = (C22751Ar2) this.A00;
                C22752Ar3 c22752Ar32 = c22751Ar22.A00;
                if (c22752Ar32 != null) {
                    c22752Ar32.DGk();
                }
                c22751Ar22.A00 = c22752Ar3;
                c22752Ar3.addResultCallback(C273418w.A0E(c22751Ar22.A04), A00(c22751Ar22, 55));
                break;
            case 57:
            case 58:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
            case 91:
            case 92:
            case 93:
            case 95:
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 105:
            case 106:
            case 107:
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
            case 109:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
            case 121:
            case 122:
            case 123:
            case 124:
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
            case 126:
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 145:
            case 146:
            case 147:
            case 149:
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
            case 151:
            case 152:
            case 153:
            default:
                A03(i, this, obj);
                break;
            case 59:
                A0K(this, obj);
                break;
            case 60:
                A0P(this, obj);
                break;
            case 64:
            case 65:
            case 66:
            case 67:
                ((Mailbox) obj).removeStoredProcedureChangedListener((InterfaceC76223ei) this.A00);
                break;
            case 68:
                A0N(this, obj);
                break;
            case 69:
                A0L(this, obj);
                break;
            case 70:
                interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                Number number2 = (Number) ((MailboxNullable) obj).value;
                objValueOf2 = number2 != null ? AbstractC93744aC.A0Y(number2) : null;
                interfaceC09350Kg.resumeWith(objValueOf2);
                break;
            case 71:
                A0M(this, obj);
                break;
            case 72:
                int iIntValue = ((C22547AnR) obj).A00.intValue();
                ViewModel viewModel = (ViewModel) this.A00;
                AbstractC42681u7.A02(null, null, new C22587Ao6(viewModel, null, iIntValue, 7), ViewModelKt.getViewModelScope(viewModel), 3);
                break;
            case 73:
                MailboxNullable mailboxNullable4 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable4, 0);
                AbstractC165617oR.A1Z((Function1) this.A00, AbstractC22359AkK.A1Y(mailboxNullable4.value));
                break;
            case 74:
                int i2 = ((C5RU) obj).A00;
                if (i2 == 0) {
                    JewelFriendRequestActionsBottomSheetFragment jewelFriendRequestActionsBottomSheetFragment = (JewelFriendRequestActionsBottomSheetFragment) this.A00;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    C27536Cws c27536Cws = jewelFriendRequestActionsBottomSheetFragment.A02;
                    if (c27536Cws != null) {
                        c27536Cws.A00(C0RG.A00);
                        break;
                    }
                } else if (i2 == 1) {
                    JewelFriendRequestActionsBottomSheetFragment jewelFriendRequestActionsBottomSheetFragment2 = (JewelFriendRequestActionsBottomSheetFragment) this.A00;
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    C27536Cws c27536Cws2 = jewelFriendRequestActionsBottomSheetFragment2.A02;
                    if (c27536Cws2 != null) {
                        Integer num = C0RG.A00;
                        C24750yX.A0G(num, 0);
                        c27536Cws2.A03.A01(AbstractC22353AkE.A0v(c27536Cws2.A00, num.intValue() != 0 ? 2132031615 : 2132017746));
                        break;
                    }
                }
                break;
            case 75:
                int i3 = ((C5RU) obj).A00;
                if (i3 == 0) {
                    JewelFriendRequestActionsBottomSheetFragment jewelFriendRequestActionsBottomSheetFragment3 = (JewelFriendRequestActionsBottomSheetFragment) this.A00;
                    CHG chg3 = MigBottomSheetDialogFragment.A00;
                    C27536Cws c27536Cws3 = jewelFriendRequestActionsBottomSheetFragment3.A02;
                    if (c27536Cws3 != null) {
                        c27536Cws3.A00(C0RG.A01);
                        break;
                    }
                } else if (i3 == 1) {
                    JewelFriendRequestActionsBottomSheetFragment jewelFriendRequestActionsBottomSheetFragment4 = (JewelFriendRequestActionsBottomSheetFragment) this.A00;
                    CHG chg4 = MigBottomSheetDialogFragment.A00;
                    C27536Cws c27536Cws4 = jewelFriendRequestActionsBottomSheetFragment4.A02;
                    if (c27536Cws4 != null) {
                        Integer num2 = C0RG.A01;
                        C24750yX.A0G(num2, 0);
                        c27536Cws4.A03.A01(AbstractC22353AkE.A0v(c27536Cws4.A00, num2.intValue() != 0 ? 2132031615 : 2132017746));
                        break;
                    }
                }
                break;
            case 144:
                CQLResultSet cQLResultSet16 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C22442Alh) this.A00).A02;
                cc7 = null;
                if (cQLResultSet16 != null) {
                    cc7 = new C133726Px(cQLResultSet16);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 148:
                CQLResultSet cQLResultSet17 = (CQLResultSet) obj;
                mailboxObservableImpl = ((C22564Anj) this.A00).A04;
                if (cQLResultSet17 != null) {
                    cc7 = new C25785CCx(cQLResultSet17);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(cc7));
                break;
            case 154:
                ECS ecs2 = (ECS) ((MailboxNullable) obj).value;
                Integer numValueOf = ecs2 != null ? Integer.valueOf(ecs2.mResultSet.getCount()) : null;
                boolean z4 = false;
                if ((numValueOf == null || numValueOf.intValue() != 0) && ecs2 != null && C24750yX.areEqual(ecs2.mResultSet.getNullableBoolean(0, 7), true)) {
                    z4 = true;
                }
                ((C113205Sr) this.A00).A04.DG3(Boolean.valueOf(z4));
                break;
        }
    }

    @NeverInline
    public C22388Ako(Object obj, int i) {
        this.f868$t = i;
        this.A00 = obj;
    }
}
